
package com.dompetdeadline.view;

import com.dompetdeadline.model.Kategori;
import com.dompetdeadline.service.KategoriService;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class KategoriPanel extends JPanel {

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

    private final KategoriService kategoriService = new KategoriService();

    private final JTextField txtNama = new JTextField();

    private final JComboBox<String> cmbJenis =
            new JComboBox<>(new String[]{"Pemasukan", "Pengeluaran"});

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Nama Kategori", "Jenis"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabel = new JTable(model);

    public KategoriPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(22, 25, 22, 25));
        setBackground(LATAR);

        JLabel judul = new JLabel("Pengelolaan Kategori");
        judul.setFont(new Font("Arial", Font.BOLD, 24));
        judul.setForeground(UNGU_TUA);

        JLabel deskripsi = new JLabel(
                "Kelola kategori untuk mengelompokkan pemasukan dan pengeluaran."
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

        aturTampilanTabel();

        add(atas, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buatTombol(), BorderLayout.SOUTH);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                isiFormDariTabel();
            }
        });

        refreshTabel();
    }

    private void aturTampilanTabel() {
        tabel.setFont(new Font("Arial", Font.PLAIN, 13));
        tabel.setForeground(TEKS);
        tabel.setBackground(PUTIH);
        tabel.setRowHeight(34);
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

        txtNama.setFont(new Font("Arial", Font.PLAIN, 13));
        txtNama.setForeground(TEKS);
        txtNama.setBackground(PUTIH);
        txtNama.setCaretColor(UNGU_TUA);
        txtNama.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 207, 233)
                ),
                BorderFactory.createEmptyBorder(7, 9, 7, 9)
        ));

        cmbJenis.setFont(new Font("Arial", Font.PLAIN, 13));
        cmbJenis.setBackground(PUTIH);
    }

    private JPanel buatForm() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 12, 10));
        panel.setBackground(PUTIH);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 207, 233)
                        ),
                        "Data Kategori",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Arial", Font.BOLD, 14),
                        UNGU_TUA
                ),
                BorderFactory.createEmptyBorder(12, 15, 15, 15)
        ));

        tambahLabel(panel, "Nama Kategori:");
        panel.add(txtNama);

        tambahLabel(panel, "Jenis Kategori:");
        panel.add(cmbJenis);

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

        tambah.addActionListener(e -> tambahKategori());
        ubah.addActionListener(e -> ubahKategori());
        hapus.addActionListener(e -> hapusKategori());
        bersihkan.addActionListener(e -> bersihkanForm());

        panel.add(tambah);
        panel.add(ubah);
        panel.add(hapus);
        panel.add(bersihkan);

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

    private Kategori ambilDataForm() {
        String nama = txtNama.getText().trim();
        String jenis = cmbJenis.getSelectedItem().toString();

        return new Kategori(0, nama, jenis);
    }

    private void tambahKategori() {
        try {
            kategoriService.tambah(ambilDataForm());

            JOptionPane.showMessageDialog(
                    this, "Kategori berhasil ditambahkan."
            );

            bersihkanForm();
            refreshTabel();

        } catch (Exception e) {
            tampilkanError(e);
        }
    }

    private void ubahKategori() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih kategori yang ingin diubah."
            );
            return;
        }

        try {
            Kategori kategori = ambilDataForm();
            kategori.setId((int) model.getValueAt(baris, 0));

            kategoriService.ubah(kategori);

            JOptionPane.showMessageDialog(
                    this, "Kategori berhasil diubah."
            );

            bersihkanForm();
            refreshTabel();

        } catch (Exception e) {
            tampilkanError(e);
        }
    }

    private void hapusKategori() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih kategori yang ingin dihapus."
            );
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus kategori ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                int id = (int) model.getValueAt(baris, 0);

                kategoriService.hapus(id);

                JOptionPane.showMessageDialog(
                        this, "Kategori berhasil dihapus."
                );

                bersihkanForm();
                refreshTabel();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        this,
                        "Kategori tidak dapat dihapus. Pastikan kategori " +
                        "belum digunakan oleh transaksi.\n\n" +
                        e.getMessage(),
                        "Gagal Menghapus",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        }
    }

    private void refreshTabel() {
        try {
            model.setRowCount(0);

            for (Kategori kategori : kategoriService.getAll()) {
                model.addRow(new Object[]{
                        kategori.getId(),
                        kategori.getNama(),
                        kategori.getJenis()
                });
            }

        } catch (Exception e) {
            tampilkanError(e);
        }
    }

    private void isiFormDariTabel() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            return;
        }

        txtNama.setText(model.getValueAt(baris, 1).toString());
        cmbJenis.setSelectedItem(model.getValueAt(baris, 2).toString());
    }

    private void bersihkanForm() {
        txtNama.setText("");
        cmbJenis.setSelectedIndex(0);
        tabel.clearSelection();
        txtNama.requestFocus();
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