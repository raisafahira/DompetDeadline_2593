package com.dompetdeadline.service;

import com.dompetdeadline.model.Tugas;
import com.dompetdeadline.repository.TugasRepository;
import java.sql.SQLException;
import java.util.List;

public class TugasService {

    private final TugasRepository repository = new TugasRepository();

    public List<Tugas> getAll() throws SQLException {
        return repository.findAll();
    }

    public void tambah(Tugas tugas) throws SQLException {
        validasi(tugas);
        repository.save(tugas);
    }

    public void ubah(Tugas tugas) throws SQLException {
    validasi(tugas);

    if (tugas.getId() <= 0) {
        throw new IllegalArgumentException("ID tugas tidak valid.");
    }

    repository.update(tugas);
}

    public void hapus(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID tugas tidak valid.");
        }
        repository.delete(id);
    }

    private void validasi(Tugas tugas) {
        if (tugas == null) {
            throw new IllegalArgumentException("Data tugas tidak boleh kosong.");
        }

        if (tugas.getJudul() == null || tugas.getJudul().isBlank()) {
            throw new IllegalArgumentException("Judul tugas wajib diisi.");
        }

        if (tugas.getMataKuliah() == null ||
            tugas.getMataKuliah().isBlank()) {
            throw new IllegalArgumentException("Mata kuliah wajib diisi.");
        }

        tugas.setJudul(tugas.getJudul().trim());
        tugas.setMataKuliah(tugas.getMataKuliah().trim());

        if (tugas.getTenggat() == null) {
            throw new IllegalArgumentException("Tanggal deadline wajib diisi.");
        }

        if (tugas.getPrioritas() == null ||
            !(tugas.getPrioritas().equalsIgnoreCase("Rendah") ||
              tugas.getPrioritas().equalsIgnoreCase("Sedang") ||
              tugas.getPrioritas().equalsIgnoreCase("Tinggi"))) {
            throw new IllegalArgumentException(
                "Prioritas harus Rendah, Sedang, atau Tinggi."
            );
        }
    }
}