package com.dompetdeadline.repository;

import com.dompetdeadline.model.Kategori;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KategoriRepository {

    public List<Kategori> findAll() throws SQLException {
        List<Kategori> daftar = new ArrayList<>();
        String sql = "SELECT * FROM kategori ORDER BY id";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(new Kategori(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("jenis")
                ));
            }
        }
        return daftar;
    }

    public void save(Kategori kategori) throws SQLException {
        String sql = "INSERT INTO kategori (nama, jenis) VALUES (?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kategori.getNama());
            ps.setString(2, kategori.getJenis());
            ps.executeUpdate();
        }
    }

    public void update(Kategori kategori) throws SQLException {
        String sql = "UPDATE kategori SET nama = ?, jenis = ? WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kategori.getNama());
            ps.setString(2, kategori.getJenis());
            ps.setInt(3, kategori.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM kategori WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}