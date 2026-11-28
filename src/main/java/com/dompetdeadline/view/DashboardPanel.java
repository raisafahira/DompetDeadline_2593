package com.dompetdeadline.view;

import com.dompetdeadline.model.Kategori;
import com.dompetdeadline.model.Tugas;
import com.dompetdeadline.model.Transaksi;
import com.dompetdeadline.service.KategoriService;
import com.dompetdeadline.service.TugasService;
import com.dompetdeadline.service.TransaksiService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;

public class DashboardPanel extends JPanel {

    private static final Color LATAR = new Color(250, 247, 253);
    private static final Color UNGU = new Color(153, 119, 190);
    private static final Color TEKS = new Color(76, 65, 89);
    private static final Color GARIS = new Color(232, 224, 240);

    private final KategoriService kategoriService = new KategoriService();
    private final TugasService tugasService = new TugasService();
    private final TransaksiService transaksiService = new TransaksiService();

    private final JLabel lblSaldo = new JLabel("Rp0");
    private final JLabel lblPemasukan = new JLabel("Rp0");
    private final JLabel lblPengeluaran = new JLabel("Rp0");
    private final JLabel lblBiayaTugas = new JLabel("Rp0");

    private final GrafikPengeluaranPanel grafik =
            new GrafikPengeluaranPanel();

    private final DefaultTableModel model = new DefaultTableModel(
    new String[]{"Nama Tugas", "Mata Kuliah", "Deadline", "Prioritas", "Biaya", "Status"}, 0
) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabel = new JTable(model);

    public DashboardPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(10, 5, 10, 5));
        setBackground(LATAR);

        // JUDUL DASHBOARD
        JLabel judul = new JLabel("Dashboard");
        judul.setFont(new Font("SansSerif", Font.BOLD, 27));
        judul.setForeground(TEKS);

        JLabel subjudul = new JLabel(
                "Ringkasan keuangan dan deadline tugas kamu"
        );
        subjudul.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subjudul.setForeground(new Color(135, 122, 148));

        JPanel bagianAtas = new JPanel(new BorderLayout(5, 5));
        bagianAtas.setOpaque(false);
        bagianAtas.add(judul, BorderLayout.NORTH);
        bagianAtas.add(subjudul, BorderLayout.SOUTH);

        // KARTU RINGKASAN
        JPanel kartu = new JPanel(new GridLayout(1, 4, 12, 12));
        kartu.setOpaque(false);

        kartu.add(buatKartu(
                "Saldo Saat Ini", lblSaldo,
                new Color(237, 227, 248),
                new Color(91, 68, 119)
        ));

        kartu.add(buatKartu(
                "Total Pemasukan", lblPemasukan,
                new Color(223, 241, 230),
                new Color(53, 107, 80)
        ));

        kartu.add(buatKartu(
                "Total Pengeluaran", lblPengeluaran,
                new Color(249, 225, 235),
                new Color(140, 80, 106)
        ));

        kartu.add(buatKartu(
                "Biaya Tugas Aktif", lblBiayaTugas,
                new Color(249, 239, 218),
                new Color(130, 99, 51)
        ));

        JPanel atas = new JPanel(new BorderLayout(15, 18));
        atas.setOpaque(false);
        atas.add(bagianAtas, BorderLayout.NORTH);
        atas.add(kartu, BorderLayout.CENTER);

        // JUDUL GRAFIK DAN TABEL
        JLabel judulGrafik = buatJudulBagian(
                "Grafik Pengeluaran per Kategori"
        );

        JLabel judulTabel = buatJudulBagian(
                "3 Deadline Terdekat"
        );

        // TAMPILAN TABEL
        tabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tabel.setRowHeight(36);
        tabel.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabel.setShowGrid(true);
        tabel.setGridColor(GARIS);
        tabel.setSelectionBackground(new Color(237, 227, 248));
        tabel.setSelectionForeground(TEKS);
        tabel.setFillsViewportHeight(true);

        JTableHeader header = tabel.getTableHeader();
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        header.setBackground(new Color(239, 230, 248));
        header.setForeground(new Color(91, 68, 119));
        header.setPreferredSize(new Dimension(0, 38));
        header.setReorderingAllowed(false);

int[] lebarKolom = {120, 95, 85, 70, 90, 85};

for (int i = 0; i < lebarKolom.length; i++) {
    tabel.getColumnModel()
            .getColumn(i)
            .setPreferredWidth(lebarKolom[i]);
}

        DefaultTableCellRenderer renderer =
        new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value,
                    boolean isSelected, boolean hasFocus,
                    int row, int column
            ) {
                Component komponen =
                        super.getTableCellRendererComponent(
                                table, value, isSelected,
                                hasFocus, row, column
                        );

                if (!isSelected) {
                    komponen.setBackground(
                            row % 2 == 0
                                    ? Color.WHITE
                                    : new Color(250, 247, 253)
                    );
                    komponen.setForeground(TEKS);

                    if (column == 5) {
                        if ("Terlambat".equals(value)) {
                            komponen.setBackground(
                                    new Color(249, 225, 235)
                            );
                            komponen.setForeground(
                                    new Color(160, 65, 90)
                            );
                        } else if ("Hari ini".equals(value)) {
                            komponen.setBackground(
                                    new Color(249, 239, 218)
                            );
                            komponen.setForeground(
                                    new Color(130, 99, 51)
                            );
                        } else if ("Mendatang".equals(value)) {
                            komponen.setBackground(
                                    new Color(223, 241, 230)
                            );
                            komponen.setForeground(
                                    new Color(53, 107, 80)
                            );
                        }
                    }
                }

                setBorder(new EmptyBorder(5, 8, 5, 8));
                return komponen;
            }
        };

        tabel.setDefaultRenderer(Object.class, renderer);

        JScrollPane scrollTabel = new JScrollPane(tabel);
        scrollTabel.setBorder(
                BorderFactory.createLineBorder(GARIS)
        );
        scrollTabel.getViewport().setBackground(Color.WHITE);

        // TOMBOL MUAT ULANG
        JButton btnRefresh = new JButton("Muat Ulang");
        btnRefresh.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnRefresh.setForeground(new Color(91, 68, 119));
        btnRefresh.setBackground(new Color(237, 227, 248));
        btnRefresh.setFocusPainted(false);
        btnRefresh.setBorderPainted(false);
        btnRefresh.setOpaque(true);
        btnRefresh.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
        btnRefresh.setPreferredSize(new Dimension(0, 38));

        btnRefresh.addActionListener(e -> {
            muatDashboard();
            grafik.muatData();
        });

        JPanel bagianTabel = new JPanel(new BorderLayout(10, 10));
        bagianTabel.setOpaque(false);
        bagianTabel.add(judulTabel, BorderLayout.NORTH);
        bagianTabel.add(scrollTabel, BorderLayout.CENTER);
        bagianTabel.add(btnRefresh, BorderLayout.SOUTH);

        // PANEL GRAFIK
        JPanel panelGrafik = new JPanel(new BorderLayout(5, 10));
        panelGrafik.setBackground(Color.WHITE);
        panelGrafik.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GARIS),
                new EmptyBorder(15, 15, 15, 15)
        ));
        panelGrafik.add(judulGrafik, BorderLayout.NORTH);
        panelGrafik.add(grafik, BorderLayout.CENTER);

        // BAGIAN BAWAH
        JPanel bagianBawah = new JPanel(
                new GridLayout(1, 2, 15, 15)
        );
        bagianBawah.setOpaque(false);

        JPanel panelDeadline = new JPanel(new BorderLayout());
        panelDeadline.setOpaque(false);
        panelDeadline.add(bagianTabel, BorderLayout.CENTER);

        bagianBawah.add(panelGrafik);
        bagianBawah.add(panelDeadline);

        // GABUNGKAN DASHBOARD
        JPanel konten = new JPanel(new BorderLayout(15, 20));
        konten.setOpaque(false);
        konten.add(atas, BorderLayout.NORTH);
        konten.add(bagianBawah, BorderLayout.CENTER);

        add(konten, BorderLayout.CENTER);

        muatDashboard();
    }

    private JLabel buatJudulBagian(String teks) {
        JLabel label = new JLabel(teks);
        label.setFont(new Font("SansSerif", Font.BOLD, 17));
        label.setForeground(TEKS);
        return label;
    }

    private JPanel buatKartu(
            String judul,
            JLabel nilai,
            Color warna,
            Color warnaTeks
    ) {
        JPanel panel = new JPanel(new BorderLayout(5, 12));
        panel.setBackground(warna);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(warna),
                new EmptyBorder(17, 14, 17, 14)
        ));

        JLabel labelJudul = new JLabel(judul);
        labelJudul.setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );
        labelJudul.setForeground(warnaTeks);

        nilai.setFont(
                new Font("SansSerif", Font.BOLD, 21)
        );
        nilai.setForeground(warnaTeks);

        panel.add(labelJudul, BorderLayout.NORTH);
        panel.add(nilai, BorderLayout.CENTER);

        return panel;
    }

    private void muatDashboard() {
        try {
            List<Kategori> kategoriList = kategoriService.getAll();
            List<Tugas> tugasList = tugasService.getAll();
            List<Transaksi> transaksiList = transaksiService.getAll();

            Map<Integer, String> jenisKategori = new HashMap<>();

            for (Kategori kategori : kategoriList) {
                jenisKategori.put(
                        kategori.getId(), kategori.getJenis()
                );
            }

            long pemasukan = 0;
            long pengeluaran = 0;

            Map<Integer, Long> biayaPerTugas = new HashMap<>();

            for (Transaksi transaksi : transaksiList) {
                String jenis = jenisKategori.get(
                        transaksi.getKategoriId()
                );

                if ("Pemasukan".equalsIgnoreCase(jenis)) {
                    pemasukan += transaksi.getJumlah();

                } else if ("Pengeluaran".equalsIgnoreCase(jenis)) {
                    pengeluaran += transaksi.getJumlah();

                    Integer tugasId = transaksi.getTugasId();

                    if (tugasId != null) {
                        biayaPerTugas.merge(
                                tugasId,
                                transaksi.getJumlah(),
                                Long::sum
                        );
                    }
                }
            }

            lblPemasukan.setText(formatRupiah(pemasukan));
            lblPengeluaran.setText(formatRupiah(pengeluaran));
            lblSaldo.setText(formatRupiah(pemasukan - pengeluaran));

            List<Tugas> tugasAktif = new ArrayList<>();
            long totalBiayaAktif = 0;

            for (Tugas tugas : tugasList) {
                if (!tugas.isSelesai()) {
                    tugasAktif.add(tugas);

                    totalBiayaAktif += biayaPerTugas.getOrDefault(
                            tugas.getId(), 0L
                    );
                }
            }

            lblBiayaTugas.setText(formatRupiah(totalBiayaAktif));

            tugasAktif.sort(
                    Comparator.comparing(Tugas::getTenggat)
            );

            model.setRowCount(0);

            int jumlahDitampilkan = Math.min(3, tugasAktif.size());

           for (int i = 0; i < jumlahDitampilkan; i++) {
    Tugas tugas = tugasAktif.get(i);

    LocalDate hariIni = LocalDate.now();
    LocalDate tenggat = tugas.getTenggat();

    String status;

    if (tenggat.isBefore(hariIni)) {
        status = "Terlambat";
    } else if (tenggat.isEqual(hariIni)) {
        status = "Hari ini";
    } else {
        status = "Mendatang";
    }

    model.addRow(new Object[]{
        tugas.getJudul(),
        tugas.getMataKuliah(),
        tugas.getTenggat(),
        tugas.getPrioritas(),
        formatRupiah(biayaPerTugas.getOrDefault(tugas.getId(), 0L)),
        status
    });
}

            if (jumlahDitampilkan == 0) {
    model.addRow(new Object[]{"Belum ada tugas aktif", "-", "-", "-", "-", "-"});
}

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Gagal memuat dashboard: " + e.getMessage()
            );
        }
    }

    private String formatRupiah(long jumlah) {
        return String.format("Rp%,d", jumlah)
                .replace(',', '.');
    }
}