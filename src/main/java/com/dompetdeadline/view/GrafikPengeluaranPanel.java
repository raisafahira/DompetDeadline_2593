package com.dompetdeadline.view;

import com.dompetdeadline.model.Kategori;
import com.dompetdeadline.model.Transaksi;
import com.dompetdeadline.service.KategoriService;
import com.dompetdeadline.service.TransaksiService;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GrafikPengeluaranPanel extends JPanel {

    private final KategoriService kategoriService = new KategoriService();
    private final TransaksiService transaksiService = new TransaksiService();

    private Map<String, Long> dataPengeluaran = new LinkedHashMap<>();

    public GrafikPengeluaranPanel() {
        setPreferredSize(new Dimension(500, 300));
        setBackground(Color.WHITE);
        muatData();
    }

    public void muatData() {
        try {
            dataPengeluaran.clear();

            List<Kategori> kategoriList = kategoriService.getAll();
            List<Transaksi> transaksiList = transaksiService.getAll();

            Map<Integer, String> namaKategori = new LinkedHashMap<>();

            for (Kategori kategori : kategoriList) {
                if ("Pengeluaran".equalsIgnoreCase(kategori.getJenis())) {
                    namaKategori.put(kategori.getId(), kategori.getNama());
                    dataPengeluaran.put(kategori.getNama(), 0L);
                }
            }

            for (Transaksi transaksi : transaksiList) {
                String nama = namaKategori.get(transaksi.getKategoriId());

                if (nama != null) {
                    dataPengeluaran.merge(
                            nama,
                            transaksi.getJumlah(),
                            Long::sum
                    );
                }
            }

            repaint();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Gagal memuat grafik: " + e.getMessage(),
                    "Kesalahan",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.setColor(new Color(40, 55, 75));
        g2.drawString("Grafik Pengeluaran per Kategori", 20, 30);

        if (dataPengeluaran.isEmpty()) {
            g2.setFont(new Font("Arial", Font.PLAIN, 14));
            g2.drawString("Belum ada data pengeluaran.", 20, 70);
            g2.dispose();
            return;
        }

        long nilaiMaksimum = 1;
        int lebarNamaMaksimum = 0;
        int lebarNominalMaksimum = 0;

        g2.setFont(new Font("Arial", Font.PLAIN, 12));
        FontMetrics metrics = g2.getFontMetrics();

        for (Map.Entry<String, Long> data : dataPengeluaran.entrySet()) {
            nilaiMaksimum = Math.max(nilaiMaksimum, data.getValue());

            lebarNamaMaksimum = Math.max(
                    lebarNamaMaksimum,
                    metrics.stringWidth(data.getKey())
            );

            lebarNominalMaksimum = Math.max(
                    lebarNominalMaksimum,
                    metrics.stringWidth(formatRupiah(data.getValue()))
            );
        }

        int batasNama = Math.min(180, getWidth() / 3);
        int lebarNama = Math.min(lebarNamaMaksimum, batasNama);

        int posisiBar = 20 + lebarNama + 20;
        int lebarBarMaksimum = Math.max(
                40,
                getWidth() - posisiBar - lebarNominalMaksimum - 45
        );

        int y = 65;
        int tinggiBar = 25;
        int jarak = 55;

        for (Map.Entry<String, Long> data : dataPengeluaran.entrySet()) {
            String nama = data.getKey();
            long nilai = data.getValue();

            g2.setFont(new Font("Arial", Font.PLAIN, 12));
            g2.setColor(Color.DARK_GRAY);

            String namaTampil = potongNama(nama, metrics, batasNama);
            g2.drawString(namaTampil, 20, y + 17);

            int lebar = (int) (
                    (double) nilai / nilaiMaksimum * lebarBarMaksimum
            );

            g2.setColor(new Color(65, 130, 190));

            if (lebar > 0) {
                g2.fillRoundRect(
                        posisiBar,
                        y,
                        lebar,
                        tinggiBar,
                        8,
                        8
                );
            }

            g2.setColor(Color.DARK_GRAY);
            g2.drawString(
                    formatRupiah(nilai),
                    posisiBar + lebar + 10,
                    y + 17
            );

            y += jarak;
        }

        g2.dispose();
    }

    private String potongNama(
            String nama,
            FontMetrics metrics,
            int batasLebar
    ) {
        if (metrics.stringWidth(nama) <= batasLebar) {
            return nama;
        }

        String hasil = nama;

        while (!hasil.isEmpty()
                && metrics.stringWidth(hasil + "...") > batasLebar) {
            hasil = hasil.substring(0, hasil.length() - 1);
        }

        return hasil + "...";
    }

    private String formatRupiah(long jumlah) {
        return String.format("Rp%,d", jumlah).replace(',', '.');
    }
}
