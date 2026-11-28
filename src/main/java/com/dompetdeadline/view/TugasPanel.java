
package com.dompetdeadline.view;

import com.dompetdeadline.model.Tugas;
import com.dompetdeadline.service.TugasService;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class TugasPanel extends JPanel {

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

    private final TugasService service = new TugasService();

    private final JTextField txtJudul = new JTextField();
    private final JTextField txtMataKuliah = new JTextField();
    private final JTextField txtTenggat = new JTextField();

    private final JComboBox<String> cmbPrioritas =
            new JComboBox<>(new String[]{"Rendah", "Sedang", "Tinggi"});

    private final JCheckBox chkSelesai =
            new JCheckBox("Tugas sudah selesai");

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Judul Tugas", "Mata Kuliah",
                    "Deadline", "Prioritas", "Status"}, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabel = new JTable(model);

    public TugasPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(22, 25, 22, 25));
        setBackground(LATAR);

        JLabel judul = new JLabel("Pengelolaan Tugas");
        judul.setFont(new Font("Arial", Font.BOLD, 24));
        judul.setForeground(UNGU_TUA);

        JLabel deskripsi = new JLabel(
                "Atur tugas kuliah, deadline, prioritas, dan status pengerjaan."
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

        JPanel bagianAtas = new JPanel(new BorderLayout(0, 12));
        bagianAtas.setBackground(LATAR);
        bagianAtas.add(bagianJudul, BorderLayout.NORTH);
        bagianAtas.add(buatForm(), BorderLayout.CENTER);

        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(new Color(229, 218, 239))
        );
        scrollPane.getViewport().setBackground(PUTIH);

        aturTampilanTabel();

        add(bagianAtas, BorderLayout.NORTH);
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
        tabel.setRowHeight(32);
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

        aturInput(txtJudul);
        aturInput(txtMataKuliah);
        aturInput(txtTenggat);

        cmbPrioritas.setFont(new Font("Arial", Font.PLAIN, 13));
        cmbPrioritas.setBackground(PUTIH);

        chkSelesai.setFont(new Font("Arial", Font.PLAIN, 13));
        chkSelesai.setForeground(TEKS);
        chkSelesai.setBackground(PUTIH);
        chkSelesai.setFocusPainted(false);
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
                        "Data Tugas",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Arial", Font.BOLD, 14),
                        UNGU_TUA
                ),
                BorderFactory.createEmptyBorder(12, 15, 15, 15)
        ));

        tambahLabel(panel, "Judul Tugas:");
        panel.add(txtJudul);

        tambahLabel(panel, "Mata Kuliah:");
        panel.add(txtMataKuliah);

        tambahLabel(panel, "Deadline (yyyy-MM-dd):");
        panel.add(txtTenggat);

        tambahLabel(panel, "Prioritas:");
        panel.add(cmbPrioritas);

        tambahLabel(panel, "Status:");
        panel.add(chkSelesai);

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

        JButton btnTambah = buatButton("Tambah", HIJAU);
        JButton btnUbah = buatButton("Ubah", UNGU_MUDA);
        JButton btnHapus = buatButton("Hapus", PINK);
        JButton btnBersihkan = buatButton("Bersihkan", KREM);

        btnTambah.addActionListener(e -> tambahTugas());
        btnUbah.addActionListener(e -> ubahTugas());
        btnHapus.addActionListener(e -> hapusTugas());
        btnBersihkan.addActionListener(e -> bersihkanForm());

        panel.add(btnTambah);
        panel.add(btnUbah);
        panel.add(btnHapus);
        panel.add(btnBersihkan);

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

    private Tugas ambilDataDariForm() {
        String judul = txtJudul.getText().trim();
        String mataKuliah = txtMataKuliah.getText().trim();
        String tanggal = txtTenggat.getText().trim();

        LocalDate tenggat = LocalDate.parse(tanggal);

        return new Tugas(
                0,
                judul,
                mataKuliah,
                tenggat,
                cmbPrioritas.getSelectedItem().toString(),
                chkSelesai.isSelected()
        );
    }

    private void tambahTugas() {
        try {
            Tugas tugas = ambilDataDariForm();
            service.tambah(tugas);

            JOptionPane.showMessageDialog(
                    this, "Tugas berhasil ditambahkan."
            );
            bersihkanForm();
            refreshTabel();

        } catch (Exception e) {
            tampilkanError(e);
        }
    }

    private void ubahTugas() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih tugas yang ingin diubah."
            );
            return;
        }

        try {
            int id = (int) model.getValueAt(baris, 0);
            Tugas tugas = ambilDataDariForm();
            tugas.setId(id);

            service.ubah(tugas);

            JOptionPane.showMessageDialog(
                    this, "Tugas berhasil diubah."
            );
            bersihkanForm();
            refreshTabel();

        } catch (Exception e) {
            tampilkanError(e);
        }
    }

    private void hapusTugas() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih tugas yang ingin dihapus."
            );
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus tugas ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                int id = (int) model.getValueAt(baris, 0);
                service.hapus(id);

                JOptionPane.showMessageDialog(
                        this, "Tugas berhasil dihapus."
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

            for (Tugas tugas : service.getAll()) {
                model.addRow(new Object[]{
                        tugas.getId(),
                        tugas.getJudul(),
                        tugas.getMataKuliah(),
                        tugas.getTenggat(),
                        tugas.getPrioritas(),
                        tugas.isSelesai() ? "Selesai" : "Belum selesai"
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

        txtJudul.setText(model.getValueAt(baris, 1).toString());
        txtMataKuliah.setText(model.getValueAt(baris, 2).toString());
        txtTenggat.setText(model.getValueAt(baris, 3).toString());
        cmbPrioritas.setSelectedItem(model.getValueAt(baris, 4));

        chkSelesai.setSelected(
                model.getValueAt(baris, 5).toString().equals("Selesai")
        );
    }

    private void bersihkanForm() {
        txtJudul.setText("");
        txtMataKuliah.setText("");
        txtTenggat.setText("");
        cmbPrioritas.setSelectedIndex(0);
        chkSelesai.setSelected(false);
        tabel.clearSelection();
        txtJudul.requestFocus();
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