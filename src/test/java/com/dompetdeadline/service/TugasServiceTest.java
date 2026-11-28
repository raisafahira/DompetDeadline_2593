package com.dompetdeadline.service;

import com.dompetdeadline.model.Tugas;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertThrows;

class TugasServiceTest {

    private final TugasService service = new TugasService();

    @Test
    void tugasTidakBolehKosong() {
        assertThrows(IllegalArgumentException.class,
                () -> service.tambah(null));
    }

    @Test
    void judulTugasTidakBolehKosong() {
        Tugas tugas = new Tugas(0, "", "PBO",
                LocalDate.now(), "Tinggi", false);

        assertThrows(IllegalArgumentException.class,
                () -> service.tambah(tugas));
    }

    @Test
    void mataKuliahTidakBolehKosong() {
        Tugas tugas = new Tugas(0, "Laporan Praktikum", "",
                LocalDate.now(), "Tinggi", false);

        assertThrows(IllegalArgumentException.class,
                () -> service.tambah(tugas));
    }

    @Test
    void tanggalDeadlineTidakBolehKosong() {
        Tugas tugas = new Tugas(0, "Laporan Praktikum", "PBO",
                null, "Tinggi", false);

        assertThrows(IllegalArgumentException.class,
                () -> service.tambah(tugas));
    }

    @Test
    void prioritasHarusValid() {
        Tugas tugas = new Tugas(0, "Laporan Praktikum", "PBO",
                LocalDate.now(), "Darurat", false);

        assertThrows(IllegalArgumentException.class,
                () -> service.tambah(tugas));
    }
}
