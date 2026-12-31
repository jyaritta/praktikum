package praktikum7.view;

import javafx.scene.control.TextField;
import praktikum7.dao.BukuDAO;
import praktikum7.model.Buku;

import java.sql.SQLException;
import java.util.List;

public class BukuTab extends FormTab<Buku> {
    private final BukuDAO dao = new BukuDAO();
    private final TextField judul = new TextField();
    private final TextField penulis = new TextField();
    private final TextField harga = new TextField();
    private final TextField stok = new TextField();

    public BukuTab() {
        super("Data Buku");
        tambahInput("Judul", judul);
        tambahInput("Penulis", penulis);
        tambahInput("Harga", harga);
        tambahInput("Stok", stok);
        tambahKolom("ID", Buku::getBukuId);
        tambahKolom("Judul", Buku::getJudul);
        tambahKolom("Penulis", Buku::getPenulis);
        tambahKolom("Harga", b -> String.format("%.0f", b.getHarga()));
        tambahKolom("Stok", Buku::getStok);
    }

    private Buku dariForm(int id) {
        double h = Double.parseDouble(wajib(harga, "Harga"));
        int s = Integer.parseInt(wajib(stok, "Stok"));
        if (h < 0 || s < 0) throw new IllegalArgumentException("Harga dan stok tidak boleh negatif.");
        return new Buku(id, wajib(judul, "Judul"), wajib(penulis, "Penulis"), h, s);
    }

    @Override
    protected List<Buku> ambilData() throws SQLException {
        return dao.getAll();
    }

    @Override
    protected void tambah() throws SQLException {
        dao.insert(dariForm(0));
    }

    @Override
    protected void ubah() throws SQLException {
        dao.update(dariForm(terpilih().getBukuId()));
    }

    @Override
    protected void hapus() throws SQLException {
        dao.delete(terpilih().getBukuId());
    }

    @Override
    protected void isiForm(Buku b) {
        judul.setText(b.getJudul());
        penulis.setText(b.getPenulis());
        harga.setText(String.format(java.util.Locale.US, "%.0f", b.getHarga()));
        stok.setText(String.valueOf(b.getStok()));
    }

    @Override
    protected void kosongkanForm() {
        judul.clear();
        penulis.clear();
        harga.clear();
        stok.clear();
    }
}
