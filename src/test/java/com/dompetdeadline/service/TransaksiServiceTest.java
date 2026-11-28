package com.dompetdeadline.service;

import com.dompetdeadline.model.Transaksi;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertThrows;

class TransaksiServiceTest {

    private final TransaksiService service = new TransaksiService();

    @Test
    void transaksiTidakBolehKosong() {
        assertThrows(IllegalArgumentException.class,
                () -> service.tambah(null));
    }

    @Test
    void tanggalTransaksiTidakBolehKosong() {
        Transaksi transaksi = new Transaksi(
                0, null, 25000, 1, null, "Biaya cetak"
        );

        assertThrows(IllegalArgumentException.class,
                () -> service.tambah(transaksi));
    }

    @Test
    void jumlahTransaksiHarusLebihDariNol() {
        Transaksi transaksi = new Transaksi(
                0, LocalDate.now(), 0, 1, null, "Catatan"
        );

        assertThrows(IllegalArgumentException.class,
                () -> service.tambah(transaksi));
    }

    @Test
    void kategoriWajibDipilih() {
        Transaksi transaksi = new Transaksi(
                0, LocalDate.now(), 25000, 0, null, "Catatan"
        );

        assertThrows(IllegalArgumentException.class,
                () -> service.tambah(transaksi));
    }

    @Test
    void idTransaksiHapusHarusValid() {
        assertThrows(IllegalArgumentException.class,
                () -> service.hapus(0));
    }
}
