package com.dompetdeadline.repository;

import com.dompetdeadline.model.Transaksi;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TransaksiRepository {

    public List<Transaksi> findAll() throws SQLException {
        List<Transaksi> daftar = new ArrayList<>();
        String sql = "SELECT * FROM transaksi ORDER BY tanggal DESC, id DESC";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int tugasId = rs.getInt("tugas_id");
                Integer idTugas = rs.wasNull() ? null : tugasId;

                daftar.add(new Transaksi(
                    rs.getInt("id"),
                    LocalDate.parse(rs.getString("tanggal")),
                    rs.getLong("jumlah"),
                    rs.getInt("kategori_id"),
                    idTugas,
                    rs.getString("catatan")
                ));
            }
        }
        return daftar;
    }

    public void save(Transaksi transaksi) throws SQLException {
        String sql = """
            INSERT INTO transaksi
            (tanggal, jumlah, kategori_id, tugas_id, catatan)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, transaksi.getTanggal().toString());
            ps.setLong(2, transaksi.getJumlah());
            ps.setInt(3, transaksi.getKategoriId());

            if (transaksi.getTugasId() == null) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4, transaksi.getTugasId());
            }

            ps.setString(5, transaksi.getCatatan());
            ps.executeUpdate();
        }
    }

    public void update(Transaksi transaksi) throws SQLException {
        String sql = """
            UPDATE transaksi
            SET tanggal = ?, jumlah = ?, kategori_id = ?,
                tugas_id = ?, catatan = ?
            WHERE id = ?
            """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, transaksi.getTanggal().toString());
            ps.setLong(2, transaksi.getJumlah());
            ps.setInt(3, transaksi.getKategoriId());

            if (transaksi.getTugasId() == null) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4, transaksi.getTugasId());
            }

            ps.setString(5, transaksi.getCatatan());
            ps.setInt(6, transaksi.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM transaksi WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}