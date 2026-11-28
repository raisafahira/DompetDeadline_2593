package com.dompetdeadline.service;

import com.dompetdeadline.model.Kategori;
import com.dompetdeadline.repository.KategoriRepository;
import java.sql.SQLException;
import java.util.List;

public class KategoriService {

    private final KategoriRepository repository = new KategoriRepository();

    public List<Kategori> getAll() throws SQLException {
        return repository.findAll();
    }

    public void tambah(Kategori kategori) throws SQLException {
        validasi(kategori);
        repository.save(kategori);
    }

    public void ubah(Kategori kategori) throws SQLException {
        if (kategori.getId() <= 0) {
            throw new IllegalArgumentException("ID kategori tidak valid.");
        }
        validasi(kategori);
        repository.update(kategori);
    }

    public void hapus(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID kategori tidak valid.");
        }
        repository.delete(id);
    }

    private void validasi(Kategori kategori) {
        if (kategori == null) {
            throw new IllegalArgumentException("Kategori tidak boleh kosong.");
        }

        if (kategori.getNama() == null || kategori.getNama().isBlank()) {
            throw new IllegalArgumentException("Nama kategori wajib diisi.");
        }

        if (kategori.getJenis() == null ||
            !(kategori.getJenis().equalsIgnoreCase("Pemasukan") ||
              kategori.getJenis().equalsIgnoreCase("Pengeluaran"))) {
            throw new IllegalArgumentException(
                "Jenis harus Pemasukan atau Pengeluaran."
            );
        }
    }
}