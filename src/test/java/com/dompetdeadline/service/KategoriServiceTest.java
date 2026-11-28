package com.dompetdeadline.service;

import com.dompetdeadline.model.Kategori;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class KategoriServiceTest {

    private final KategoriService service = new KategoriService();

    @Test
    void kategoriTidakBolehKosong() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.tambah(null)
        );
    }

    @Test
    void namaKategoriTidakBolehKosong() {
        Kategori kategori = new Kategori(0, "", "Pemasukan");

        assertThrows(
                IllegalArgumentException.class,
                () -> service.tambah(kategori)
        );
    }

    @Test
    void jenisKategoriHarusValid() {
        Kategori kategori = new Kategori(0, "Investasi", "Tabungan");

        assertThrows(
                IllegalArgumentException.class,
                () -> service.tambah(kategori)
        );
    }
    @Test
void kategoriKosongTidakBolehDiubah() {
    assertThrows(
            IllegalArgumentException.class,
            () -> service.ubah(null)
    );
}
}