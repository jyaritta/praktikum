package praktikum7.dao;

import praktikum7.database.Koneksi;
import praktikum7.model.Buku;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BukuDAO {
    public List<Buku> getAll() throws SQLException {
        List<Buku> list = new ArrayList<>();
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM buku ORDER BY buku_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Buku(rs.getInt("buku_id"), rs.getString("judul"),
                        rs.getString("penulis"), rs.getDouble("harga"), rs.getInt("stok")));
            }
        }
        return list;
    }

    public void insert(Buku b) throws SQLException {
        String sql = "INSERT INTO buku (judul, penulis, harga, stok) VALUES (?, ?, ?, ?)";
        try (Connection c = Koneksi.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, b.getJudul());
            ps.setString(2, b.getPenulis());
            ps.setDouble(3, b.getHarga());
            ps.setInt(4, b.getStok());
            ps.executeUpdate();
        }
    }

    public void update(Buku b) throws SQLException {
        String sql = "UPDATE buku SET judul=?, penulis=?, harga=?, stok=? WHERE buku_id=?";
        try (Connection c = Koneksi.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, b.getJudul());
            ps.setString(2, b.getPenulis());
            ps.setDouble(3, b.getHarga());
            ps.setInt(4, b.getStok());
            ps.setInt(5, b.getBukuId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM buku WHERE buku_id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
