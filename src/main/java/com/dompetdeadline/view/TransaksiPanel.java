
package com.dompetdeadline.view;

import com.dompetdeadline.model.*;
import com.dompetdeadline.service.*;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class TransaksiPanel extends JPanel {

    // Warna tema pastel
    private static final Color LATAR = new Color(250, 247, 253);
    private static final Color PUTIH = Color.WHITE;
    private static final Color UNGU = new Color(153, 119, 190);
    private static final Color UNGU_TUA = new Color(91, 68, 119);
    private static final Color UNGU_MUDA = new Color(239, 230, 248);
    private static final Color PINK = new Color(250, 225, 235);
    private static final Color HIJAU = new Color(222, 239, 226);
    private static final Color KREM = new Color(250, 241, 218);
    private static final Color TEKS = new Color(76, 65, 89);

    private final TransaksiService transaksiService = new TransaksiService();
    private final KategoriService kategoriService = new KategoriService();
    private final TugasService tugasService = new TugasService();

    private final JComboBox<String> cmbJenis =
            new JComboBox<>(new String[]{"Pemasukan", "Pengeluaran"});

    private final JComboBox<Kategori> cmbKategori = new JComboBox<>();
    private final JComboBox<Tugas> cmbTugas = new JComboBox<>();

    private final JTextField txtTanggal =
            new JTextField(LocalDate.now().toString());

    private final JTextField txtJumlah = new JTextField();
    private final JTextField txtCatatan = new JTextField();

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Tanggal", "Jenis", "Kategori",
                    "Jumlah (Rp)", "Tugas", "Catatan"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabel = new JTable(model);

    private List<Kategori> daftarKategori = new ArrayList<>();
    private List<Tugas> daftarTugas = new ArrayList<>();

    public TransaksiPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(22, 25, 22, 25));
        setBackground(LATAR);

        JLabel judul = new JLabel("Pengelolaan Transaksi");
        judul.setFont(new Font("Arial", Font.BOLD, 24));
        judul.setForeground(UNGU_TUA);

        JLabel deskripsi = new JLabel(
                "Catat dan kelola pemasukan serta pengeluaranmu."
        );
        deskripsi.setFont(new Font("Arial", Font.PLAIN, 13));
        deskripsi.setForeground(new Color(130, 116, 143));

        JPanel bagianJudul = new JPanel();
        bagianJudul.setLayout(new BoxLayout(bagianJudul, BoxLayout.Y_AXIS));
        bagianJudul.setBackground(LATAR);
        bagianJudul.add(judul);
        bagianJudul.add(Box.createVerticalStrut(5));
        bagianJudul.add(deskripsi);
        bagianJudul.add(Box.createVerticalStrut(15));

        JPanel atas = new JPanel(new BorderLayout(0, 12));
        atas.setBackground(LATAR);
        atas.add(bagianJudul, BorderLayout.NORTH);
        atas.add(buatForm(), BorderLayout.CENTER);

        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(new Color(229, 218, 239))
        );
        scrollPane.getViewport().setBackground(PUTIH);

        aturTampilan();

        add(atas, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buatTombol(), BorderLayout.SOUTH);

        aturCombo();
        cmbJenis.addActionListener(e -> filterKategori());

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                isiFormDariTabel();
            }
        });

        muatPilihan();
        refreshTabel();
    }

    private void aturTampilan() {
        // Tampilan tabel
        tabel.setFont(new Font("Arial", Font.PLAIN, 13));
        tabel.setForeground(TEKS);
        tabel.setBackground(PUTIH);
        tabel.setRowHeight(30);
        tabel.setGridColor(new Color(239, 232, 245));
        tabel.setShowGrid(true);
        tabel.setSelectionBackground(UNGU_MUDA);
        tabel.setSelectionForeground(UNGU_TUA);
        tabel.setFillsViewportHeight(true);

        tabel.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );
        tabel.getTableHeader().setBackground(UNGU_MUDA);
        tabel.getTableHeader().setForeground(UNGU_TUA);
        tabel.getTableHeader().setPreferredSize(new Dimension(0, 36));
        tabel.getTableHeader().setReorderingAllowed(false);

        // Tampilan input
        aturInput(txtTanggal);
        aturInput(txtJumlah);
        aturInput(txtCatatan);

        cmbJenis.setFont(new Font("Arial", Font.PLAIN, 13));
        cmbKategori.setFont(new Font("Arial", Font.PLAIN, 13));
        cmbTugas.setFont(new Font("Arial", Font.PLAIN, 13));

        cmbJenis.setBackground(PUTIH);
        cmbKategori.setBackground(PUTIH);
        cmbTugas.setBackground(PUTIH);
    }

    private void aturInput(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setForeground(TEKS);
        field.setBackground(PUTIH);
        field.setCaretColor(UNGU_TUA);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 207, 233)
                ),
                BorderFactory.createEmptyBorder(7, 9, 7, 9)
        ));
    }

    private JPanel buatForm() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 12, 10));
        panel.setBackground(PUTIH);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 207, 233)
                        ),
                        "Data Transaksi",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Arial", Font.BOLD, 14),
                        UNGU_TUA
                ),
                BorderFactory.createEmptyBorder(12, 15, 15, 15)
        ));

        tambahLabel(panel, "Jenis Transaksi:");
        panel.add(cmbJenis);

        tambahLabel(panel, "Tanggal (yyyy-MM-dd):");
        panel.add(txtTanggal);

        tambahLabel(panel, "Jumlah (Rp):");
        panel.add(txtJumlah);

        tambahLabel(panel, "Kategori:");
        panel.add(cmbKategori);

        tambahLabel(panel, "Hubungkan dengan Tugas:");
        panel.add(cmbTugas);

        tambahLabel(panel, "Catatan:");
        panel.add(txtCatatan);

        return panel;
    }

    private void tambahLabel(JPanel panel, String teks) {
        JLabel label = new JLabel(teks);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(TEKS);
        panel.add(label);
    }

    private JPanel buatTombol() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 9, 5));
        panel.setBackground(LATAR);

        JButton tambah = buatButton("Tambah", HIJAU);
        JButton ubah = buatButton("Ubah", UNGU_MUDA);
        JButton hapus = buatButton("Hapus", PINK);
        JButton bersihkan = buatButton("Bersihkan", KREM);
        JButton ekspor = buatButton("Ekspor CSV", new Color(225, 235, 249));

        tambah.addActionListener(e -> tambahTransaksi());
        ubah.addActionListener(e -> ubahTransaksi());
        hapus.addActionListener(e -> hapusTransaksi());
        bersihkan.addActionListener(e -> bersihkanForm());
        ekspor.addActionListener(e -> eksporCsv());

        panel.add(tambah);
        panel.add(ubah);
        panel.add(hapus);
        panel.add(bersihkan);
        panel.add(ekspor);

        return panel;
    }

    private JButton buatButton(String teks, Color warna) {
        JButton button = new JButton(teks);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(UNGU_TUA);
        button.setBackground(warna);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 216, 235)
                ),
                BorderFactory.createEmptyBorder(9, 15, 9, 15)
        ));
        return button;
    }

    private void aturCombo() {
        cmbKategori.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean selected, boolean focus) {
                super.getListCellRendererComponent(
                        list, value, index, selected, focus);
                setText(value == null ? "Pilih kategori" :
                        ((Kategori) value).getNama());
                return this;
            }
        });

        cmbTugas.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean selected, boolean focus) {
                super.getListCellRendererComponent(
                        list, value, index, selected, focus);
                setText(value == null ? "Tidak terkait tugas" :
                        ((Tugas) value).getJudul());
                return this;
            }
        });
    }

    private void muatPilihan() {
        try {
            daftarKategori = kategoriService.getAll();
            daftarTugas = tugasService.getAll();

            cmbTugas.removeAllItems();
            cmbTugas.addItem(null);

            for (Tugas tugas : daftarTugas) {
                cmbTugas.addItem(tugas);
            }

            filterKategori();

        } catch (Exception e) {
            tampilkanError(e);
        }
    }

    private void filterKategori() {
        String jenis = cmbJenis.getSelectedItem().toString();
        cmbKategori.removeAllItems();

        for (Kategori kategori : daftarKategori) {
            if (kategori.getJenis().equalsIgnoreCase(jenis)) {
                cmbKategori.addItem(kategori);
            }
        }
    }

    private Transaksi ambilDataForm() {
        LocalDate tanggal = LocalDate.parse(txtTanggal.getText().trim());
        long jumlah = Long.parseLong(txtJumlah.getText().trim());

        Kategori kategori = (Kategori) cmbKategori.getSelectedItem();
        Tugas tugas = (Tugas) cmbTugas.getSelectedItem();

        if (kategori == null) {
            throw new IllegalArgumentException(
                    "Pilih kategori terlebih dahulu."
            );
        }

        return new Transaksi(
                0,
                tanggal,
                jumlah,
                kategori.getId(),
                tugas == null ? null : tugas.getId(),
                txtCatatan.getText().trim()
        );
    }

    private void tambahTransaksi() {
        try {
            transaksiService.tambah(ambilDataForm());
            JOptionPane.showMessageDialog(
                    this, "Transaksi berhasil ditambahkan."
            );
            bersihkanForm();
            refreshTabel();
        } catch (Exception e) {
            tampilkanError(e);
        }
    }

    private void ubahTransaksi() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih transaksi yang ingin diubah."
            );
            return;
        }

        try {
            Transaksi transaksi = ambilDataForm();
            transaksi.setId((int) model.getValueAt(baris, 0));

            transaksiService.ubah(transaksi);
            JOptionPane.showMessageDialog(
                    this, "Transaksi berhasil diubah."
            );
            bersihkanForm();
            refreshTabel();
        } catch (Exception e) {
            tampilkanError(e);
        }
    }

    private void hapusTransaksi() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih transaksi yang ingin dihapus."
            );
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus transaksi ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                int id = (int) model.getValueAt(baris, 0);
                transaksiService.hapus(id);
                JOptionPane.showMessageDialog(
                        this, "Transaksi berhasil dihapus."
                );
                bersihkanForm();
                refreshTabel();
            } catch (Exception e) {
                tampilkanError(e);
            }
        }
    }

    private void refreshTabel() {
        try {
            model.setRowCount(0);

            daftarKategori = kategoriService.getAll();
            daftarTugas = tugasService.getAll();

            for (Transaksi transaksi : transaksiService.getAll()) {
                String namaKategori = daftarKategori.stream()
                        .filter(k -> k.getId() == transaksi.getKategoriId())
                        .map(Kategori::getNama)
                        .findFirst().orElse("-");

                String namaJenis = daftarKategori.stream()
                        .filter(k -> k.getId() == transaksi.getKategoriId())
                        .map(Kategori::getJenis)
                        .findFirst().orElse("-");

                String namaTugas = "-";
                if (transaksi.getTugasId() != null) {
                    int idTugas = transaksi.getTugasId();
                    namaTugas = daftarTugas.stream()
                            .filter(t -> t.getId() == idTugas)
                            .map(Tugas::getJudul)
                            .findFirst().orElse("-");
                }

                model.addRow(new Object[]{
                        transaksi.getId(),
                        transaksi.getTanggal(),
                        namaJenis,
                        namaKategori,
                        transaksi.getJumlah(),
                        namaTugas,
                        transaksi.getCatatan()
                });
            }
        } catch (Exception e) {
            tampilkanError(e);
        }
    }

    private void isiFormDariTabel() {
        int baris = tabel.getSelectedRow();
        if (baris == -1) return;

        try {
            int id = (int) model.getValueAt(baris, 0);

            Transaksi transaksi = transaksiService.getAll().stream()
                    .filter(t -> t.getId() == id)
                    .findFirst().orElse(null);

            if (transaksi == null) return;

            Kategori kategori = daftarKategori.stream()
                    .filter(k -> k.getId() == transaksi.getKategoriId())
                    .findFirst().orElse(null);

            if (kategori != null) {
                cmbJenis.setSelectedItem(kategori.getJenis());
                filterKategori();
                cmbKategori.setSelectedItem(kategori);
            }

            txtTanggal.setText(transaksi.getTanggal().toString());
            txtJumlah.setText(String.valueOf(transaksi.getJumlah()));
            txtCatatan.setText(transaksi.getCatatan());

            cmbTugas.setSelectedIndex(0);
            if (transaksi.getTugasId() != null) {
                for (int i = 1; i < cmbTugas.getItemCount(); i++) {
                    Tugas tugas = cmbTugas.getItemAt(i);
                    if (tugas.getId() == transaksi.getTugasId()) {
                        cmbTugas.setSelectedItem(tugas);
                        break;
                    }
                }
            }
        } catch (Exception e) {
            tampilkanError(e);
        }
    }

    private void bersihkanForm() {
        cmbJenis.setSelectedItem("Pemasukan");
        txtTanggal.setText(LocalDate.now().toString());
        txtJumlah.setText("");
        txtCatatan.setText("");
        cmbTugas.setSelectedIndex(0);
        tabel.clearSelection();
        txtJumlah.requestFocus();
    }

    private void eksporCsv() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Simpan Data Transaksi");
        chooser.setSelectedFile(
                new java.io.File("transaksi_dompet_deadline.csv")
        );
        chooser.setFileFilter(
                new FileNameExtensionFilter("File CSV (*.csv)", "csv")
        );

        int hasil = chooser.showSaveDialog(this);

        if (hasil == JFileChooser.APPROVE_OPTION) {
            java.io.File file = chooser.getSelectedFile();

            if (!file.getName().toLowerCase().endsWith(".csv")) {
                file = new java.io.File(
                        file.getAbsolutePath() + ".csv"
                );
            }

            if (file.exists()) {
                int konfirmasi = JOptionPane.showConfirmDialog(
                        this,
                        "File sudah ada. Apakah ingin menggantinya?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION
                );

                if (konfirmasi != JOptionPane.YES_OPTION) {
                    return;
                }
            }

            try {
                new EksporCsvService().ekspor(file);

                JOptionPane.showMessageDialog(
                        this,
                        "Data transaksi berhasil diekspor ke:\n"
                                + file.getAbsolutePath(),
                        "Ekspor Berhasil",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } catch (Exception e) {
                tampilkanError(e);
            }
        }
    }

    private void tampilkanError(Exception e) {
        JOptionPane.showMessageDialog(
                this,
                "Terjadi kesalahan: " + e.getMessage(),
                "Peringatan",
                JOptionPane.ERROR_MESSAGE
        );
    }
}