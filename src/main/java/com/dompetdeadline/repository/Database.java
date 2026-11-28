package com.dompetdeadline.repository;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class Database {

    private static final String DB_FOLDER =
            System.getProperty("user.home") + "/.dompetdeadline";

    private static final String DB_URL =
            "jdbc:sqlite:" + DB_FOLDER + "/dompetdeadline.db";

    public static Connection getConnection() throws SQLException {
        try {
            Files.createDirectories(Path.of(DB_FOLDER));
        } catch (Exception e) {
            throw new SQLException("Gagal membuat folder database.", e);
        }

        Connection connection = DriverManager.getConnection(DB_URL);

        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        }

        return connection;
    }

    public static void createTables() {
        String kategori = """
                CREATE TABLE IF NOT EXISTS kategori (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nama TEXT NOT NULL,
                    jenis TEXT NOT NULL
                )
                """;

        String tugas = """
                CREATE TABLE IF NOT EXISTS tugas (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    judul TEXT NOT NULL,
                    mata_kuliah TEXT NOT NULL,
                    tenggat TEXT NOT NULL,
                    prioritas TEXT NOT NULL,
                    selesai INTEGER DEFAULT 0
                )
                """;

        String transaksi = """
                CREATE TABLE IF NOT EXISTS transaksi (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    tanggal TEXT NOT NULL,
                    jumlah INTEGER NOT NULL,
                    kategori_id INTEGER NOT NULL,
                    tugas_id INTEGER,
                    catatan TEXT,
                    FOREIGN KEY (kategori_id) REFERENCES kategori(id),
                    FOREIGN KEY (tugas_id) REFERENCES tugas(id)
                )
                """;

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute(kategori);
            statement.execute(tugas);
            statement.execute(transaksi);

            tambahKategoriAwal(connection);

            System.out.println("Database berhasil disiapkan!");

        } catch (SQLException e) {
            System.out.println("Gagal menyiapkan database: " + e.getMessage());
        }
    }

    private static void tambahKategoriAwal(Connection connection)
            throws SQLException {

        String sql = """
                INSERT INTO kategori (nama, jenis)
                SELECT ?, ?
                WHERE NOT EXISTS (
                    SELECT 1 FROM kategori WHERE nama = ? AND jenis = ?
                )
                """;

        String[][] data = {
                {"Uang Saku", "Pemasukan"},
                {"Makanan", "Pengeluaran"},
                {"Transportasi", "Pengeluaran"},
                {"Akademik", "Pengeluaran"}
        };

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (String[] item : data) {
                ps.setString(1, item[0]);
                ps.setString(2, item[1]);
                ps.setString(3, item[0]);
                ps.setString(4, item[1]);
                ps.executeUpdate();
            }
        }
    }
}