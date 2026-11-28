package com.dompetdeadline.service;

import com.dompetdeadline.model.Kategori;
import com.dompetdeadline.model.Tugas;
import com.dompetdeadline.model.Transaksi;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EksporCsvService {

    private final TransaksiService transaksiService = new TransaksiService();
    private final KategoriService kategoriService = new KategoriService();
    private final TugasService tugasService = new TugasService();

    public void ekspor(File file) throws IOException, SQLException {
        List<Transaksi> transaksiList = transaksiService.getAll();
        List<Kategori> kategoriList = kategoriService.getAll();
        List<Tugas> tugasList = tugasService.getAll();

        Map<Integer, Kategori> kategoriMap = new HashMap<>();
        for (Kategori kategori : kategoriList) {
            kategoriMap.put(kategori.getId(), kategori);
        }

        Map<Integer, Tugas> tugasMap = new HashMap<>();
        for (Tugas tugas : tugasList) {
            tugasMap.put(tugas.getId(), tugas);
        }

        try (BufferedWriter writer = Files.newBufferedWriter(
                file.toPath(), StandardCharsets.UTF_8)) {

            writer.write('\uFEFF');
            writer.write("Tanggal,Kategori,Jenis,Jumlah,Tugas Terkait,Catatan");
            writer.newLine();

            for (Transaksi transaksi : transaksiList) {
                Kategori kategori = kategoriMap.get(transaksi.getKategoriId());

                String namaKategori = kategori != null
                        ? kategori.getNama() : "Tidak diketahui";

                String jenis = kategori != null
                        ? kategori.getJenis() : "Tidak diketahui";

                String namaTugas = "";

                if (transaksi.getTugasId() != null) {
                    Tugas tugas = tugasMap.get(transaksi.getTugasId());

                    if (tugas != null) {
                        namaTugas = tugas.getJudul();
                    }
                }

                writer.write(
                        kolom(transaksi.getTanggal().toString()) + "," +
                        kolom(namaKategori) + "," +
                        kolom(jenis) + "," +
                        transaksi.getJumlah() + "," +
                        kolom(namaTugas) + "," +
                        kolom(transaksi.getCatatan())
                );

                writer.newLine();
            }
        }
    }

    private String kolom(String nilai) {
        if (nilai == null) {
            return "\"\"";
        }

        return "\"" + nilai.replace("\"", "\"\"") + "\"";
    }
}