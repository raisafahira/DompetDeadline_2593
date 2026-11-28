package com.dompetdeadline.service;

import com.dompetdeadline.model.Transaksi;
import com.dompetdeadline.repository.TransaksiRepository;
import java.sql.SQLException;
import java.util.List;

public class TransaksiService {

    private final TransaksiRepository repository = new TransaksiRepository();

    public List<Transaksi> getAll() throws SQLException {
        return repository.findAll();
    }

    public void tambah(Transaksi transaksi) throws SQLException {
        validasi(transaksi);
        repository.save(transaksi);
    }

    public void ubah(Transaksi transaksi) throws SQLException {
    validasi(transaksi);

    if (transaksi.getId() <= 0) {
        throw new IllegalArgumentException("ID transaksi tidak valid.");
    }

    repository.update(transaksi);
}

    public void hapus(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID transaksi tidak valid.");
        }
        repository.delete(id);
    }

    private void validasi(Transaksi transaksi) {
        if (transaksi == null) {
            throw new IllegalArgumentException(
                "Data transaksi tidak boleh kosong."
            );
        }

        if (transaksi.getTanggal() == null) {
            throw new IllegalArgumentException("Tanggal wajib diisi.");
        }

        if (transaksi.getJumlah() <= 0) {
            throw new IllegalArgumentException(
                "Jumlah transaksi harus lebih dari nol."
            );
        }

        if (transaksi.getKategoriId() <= 0) {
            throw new IllegalArgumentException("Kategori wajib dipilih.");
        }

        if (transaksi.getCatatan() == null) {
         transaksi.setCatatan("");
        } else {
           transaksi.setCatatan(transaksi.getCatatan().trim());
}
    }
}