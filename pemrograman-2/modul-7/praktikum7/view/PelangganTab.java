package praktikum7.view;

import javafx.scene.control.TextField;
import praktikum7.dao.PelangganDAO;
import praktikum7.model.Pelanggan;

import java.sql.SQLException;
import java.util.List;

public class PelangganTab extends FormTab<Pelanggan> {
    private final PelangganDAO dao = new PelangganDAO();
    private final TextField nama = new TextField();
    private final TextField email = new TextField();
    private final TextField telepon = new TextField();

    public PelangganTab() {
        super("Data Pelanggan");
        tambahInput("Nama", nama);
        tambahInput("Email", email);
        tambahInput("Telepon", telepon);
        tambahKolom("ID", Pelanggan::getPelangganId);
        tambahKolom("Nama", Pelanggan::getNama);
        tambahKolom("Email", Pelanggan::getEmail);
        tambahKolom("Telepon", Pelanggan::getTelepon);
    }

    private Pelanggan dariForm(int id) {
        return new Pelanggan(id, wajib(nama, "Nama"), wajib(email, "Email"), wajib(telepon, "Telepon"));
    }

    @Override
    protected List<Pelanggan> ambilData() throws SQLException {
        return dao.getAll();
    }

    @Override
    protected void tambah() throws SQLException {
        dao.insert(dariForm(0));
    }

    @Override
    protected void ubah() throws SQLException {
        dao.update(dariForm(terpilih().getPelangganId()));
    }

    @Override
    protected void hapus() throws SQLException {
        dao.delete(terpilih().getPelangganId());
    }

    @Override
    protected void isiForm(Pelanggan p) {
        nama.setText(p.getNama());
        email.setText(p.getEmail());
        telepon.setText(p.getTelepon());
    }

    @Override
    protected void kosongkanForm() {
        nama.clear();
        email.clear();
        telepon.clear();
    }
}
