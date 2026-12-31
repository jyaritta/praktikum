package praktikum7.dao;

import praktikum7.database.Koneksi;
import praktikum7.model.Buku;
import praktikum7.model.Pelanggan;
import praktikum7.model.Penjualan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PenjualanDAO {
    public List<Penjualan> getAll() throws SQLException {
        String sql = "SELECT * FROM penjualan j "
                + "JOIN pelanggan p ON j.pelanggan_id = p.pelanggan_id "
                + "JOIN buku b ON j.buku_id = b.buku_id ORDER BY j.penjualan_id";
        List<Penjualan> list = new ArrayList<>();
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Pelanggan p = new Pelanggan(rs.getInt("pelanggan_id"), rs.getString("nama"),
                        rs.getString("email"), rs.getString("telepon"));
                Buku b = new Buku(rs.getInt("buku_id"), rs.getString("judul"),
                        rs.getString("penulis"), rs.getDouble("harga"), rs.getInt("stok"));
                list.add(new Penjualan(rs.getInt("penjualan_id"), rs.getInt("jumlah"),
                        rs.getDouble("total_harga"), rs.getDate("tanggal").toLocalDate(), p, b));
            }
        }
        return list;
    }

    public void insert(Penjualan j) throws SQLException {
        try (Connection c = Koneksi.getConnection()) {
            c.setAutoCommit(false); // jika ada yang gagal, semua perubahan dibatalkan
            try {
                kurangiStok(c, j.getBukuId(), j.getJumlah());
                String sql = "INSERT INTO penjualan (jumlah, total_harga, tanggal, pelanggan_id, buku_id) "
                        + "VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement ps = c.prepareStatement(sql)) {
                    isiParameter(ps, j);
                    ps.executeUpdate();
                }
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }

    public void update(Penjualan j) throws SQLException {
        try (Connection c = Koneksi.getConnection()) {
            c.setAutoCommit(false);
            try {
                kembalikanStok(c, j.getPenjualanId());
                kurangiStok(c, j.getBukuId(), j.getJumlah());
                String sql = "UPDATE penjualan SET jumlah=?, total_harga=?, tanggal=?, "
                        + "pelanggan_id=?, buku_id=? WHERE penjualan_id=?";
                try (PreparedStatement ps = c.prepareStatement(sql)) {
                    isiParameter(ps, j);
                    ps.setInt(6, j.getPenjualanId());
                    ps.executeUpdate();
                }
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection c = Koneksi.getConnection()) {
            c.setAutoCommit(false);
            try {
                kembalikanStok(c, id);
                try (PreparedStatement ps = c.prepareStatement("DELETE FROM penjualan WHERE penjualan_id=?")) {
                    ps.setInt(1, id);
                    ps.executeUpdate();
                }
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }

    private void isiParameter(PreparedStatement ps, Penjualan j) throws SQLException {
        ps.setInt(1, j.getJumlah());
        ps.setDouble(2, j.getTotalHarga());
        ps.setDate(3, Date.valueOf(j.getTanggal()));
        ps.setInt(4, j.getPelangganId());
        ps.setInt(5, j.getBukuId());
    }

    private void kurangiStok(Connection c, int bukuId, int jumlah) throws SQLException {
        String sql = "UPDATE buku SET stok = stok - ? WHERE buku_id = ? AND stok >= ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, jumlah);
            ps.setInt(2, bukuId);
            ps.setInt(3, jumlah);
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Stok buku tidak mencukupi.");
            }
        }
    }

    private void kembalikanStok(Connection c, int penjualanId) throws SQLException {
        String sql = "UPDATE buku b JOIN penjualan j ON b.buku_id = j.buku_id "
                + "SET b.stok = b.stok + j.jumlah WHERE j.penjualan_id = ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, penjualanId);
            ps.executeUpdate();
        }
    }
}
