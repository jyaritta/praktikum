package praktikum7.view;

import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import praktikum7.dao.BukuDAO;
import praktikum7.dao.PelangganDAO;
import praktikum7.dao.PenjualanDAO;
import praktikum7.model.Buku;
import praktikum7.model.Pelanggan;
import praktikum7.model.Penjualan;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class PenjualanTab extends FormTab<Penjualan> {
    private final PenjualanDAO dao = new PenjualanDAO();
    private final ComboBox<Pelanggan> pelanggan = new ComboBox<>();
    private final ComboBox<Buku> buku = new ComboBox<>();
    private final TextField jumlah = new TextField();
    private final DatePicker tanggal = new DatePicker(LocalDate.now());

    public PenjualanTab() {
        super("Data Penjualan");
        tambahInput("Pelanggan", pelanggan);
        tambahInput("Buku", buku);
        tambahInput("Jumlah", jumlah);
        tambahInput("Tanggal", tanggal);
        tambahKolom("ID", Penjualan::getPenjualanId);
        tambahKolom("Jumlah", Penjualan::getJumlah);
        tambahKolom("Total Harga", j -> String.format("%.0f", j.getTotalHarga()));
        tambahKolom("Tanggal", Penjualan::getTanggal);
        tambahKolom("ID Pelanggan", Penjualan::getPelangganId);
        tambahKolom("Nama Pelanggan", j -> j.getPelanggan().getNama());
        tambahKolom("ID Buku", Penjualan::getBukuId);
        tambahKolom("Judul Buku", j -> j.getBuku().getJudul());
    }

    @Override
    protected void muatPilihan() throws SQLException {
        pelanggan.getItems().setAll(new PelangganDAO().getAll());
        buku.getItems().setAll(new BukuDAO().getAll());
        kosongkanForm();
    }

    private Penjualan dariForm(int id) {
        Pelanggan p = pelanggan.getValue();
        Buku b = buku.getValue();
        if (p == null || b == null || tanggal.getValue() == null) {
            throw new IllegalArgumentException("Pelanggan, buku, dan tanggal harus diisi.");
        }
        int n = Integer.parseInt(wajib(jumlah, "Jumlah"));
        if (n <= 0) throw new IllegalArgumentException("Jumlah harus lebih dari 0.");
        // total_harga dihitung otomatis
        return new Penjualan(id, n, b.getHarga() * n, tanggal.getValue(), p, b);
    }

    @Override
    protected List<Penjualan> ambilData() throws SQLException {
        return dao.getAll();
    }

    @Override
    protected void tambah() throws SQLException {
        dao.insert(dariForm(0));
    }

    @Override
    protected void ubah() throws SQLException {
        dao.update(dariForm(terpilih().getPenjualanId()));
    }

    @Override
    protected void hapus() throws SQLException {
        dao.delete(terpilih().getPenjualanId());
    }

    @Override
    protected void isiForm(Penjualan j) {
        pelanggan.getItems().stream()
                .filter(p -> p.getPelangganId() == j.getPelangganId())
                .findFirst().ifPresent(pelanggan::setValue);
        buku.getItems().stream()
                .filter(b -> b.getBukuId() == j.getBukuId())
                .findFirst().ifPresent(buku::setValue);
        jumlah.setText(String.valueOf(j.getJumlah()));
        tanggal.setValue(j.getTanggal());
    }

    @Override
    protected void kosongkanForm() {
        pelanggan.setValue(null);
        buku.setValue(null);
        jumlah.clear();
        tanggal.setValue(LocalDate.now());
    }
}
