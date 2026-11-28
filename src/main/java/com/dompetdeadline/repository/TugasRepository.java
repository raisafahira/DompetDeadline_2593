package com.dompetdeadline.repository;

import com.dompetdeadline.model.Tugas;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TugasRepository {

    public List<Tugas> findAll() throws SQLException {
        List<Tugas> daftar = new ArrayList<>();
        String sql = "SELECT * FROM tugas ORDER BY tenggat";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(new Tugas(
                    rs.getInt("id"),
                    rs.getString("judul"),
                    rs.getString("mata_kuliah"),
                    LocalDate.parse(rs.getString("tenggat")),
                    rs.getString("prioritas"),
                    rs.getInt("selesai") == 1
                ));
            }
        }
        return daftar;
    }

    public void save(Tugas tugas) throws SQLException {
        String sql = """
            INSERT INTO tugas
            (judul, mata_kuliah, tenggat, prioritas, selesai)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tugas.getJudul());
            ps.setString(2, tugas.getMataKuliah());
            ps.setString(3, tugas.getTenggat().toString());
            ps.setString(4, tugas.getPrioritas());
            ps.setInt(5, tugas.isSelesai() ? 1 : 0);
            ps.executeUpdate();
        }
    }

    public void update(Tugas tugas) throws SQLException {
        String sql = """
            UPDATE tugas
            SET judul = ?, mata_kuliah = ?, tenggat = ?,
                prioritas = ?, selesai = ?
            WHERE id = ?
            """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tugas.getJudul());
            ps.setString(2, tugas.getMataKuliah());
            ps.setString(3, tugas.getTenggat().toString());
            ps.setString(4, tugas.getPrioritas());
            ps.setInt(5, tugas.isSelesai() ? 1 : 0);
            ps.setInt(6, tugas.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM tugas WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}