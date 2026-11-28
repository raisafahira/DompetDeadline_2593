
package com.dompetdeadline;

import com.dompetdeadline.repository.Database;
import com.dompetdeadline.service.PengingatDeadline;
import com.dompetdeadline.view.DashboardPanel;
import com.dompetdeadline.view.KategoriPanel;
import com.dompetdeadline.view.TugasPanel;
import com.dompetdeadline.view.TransaksiPanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Main {

    private static final Color LATAR = new Color(250, 247, 253);
    private static final Color SIDEBAR = new Color(239, 230, 248);
    private static final Color UNGU = new Color(153, 119, 190);
    private static final Color UNGU_TUA = new Color(91, 68, 119);
    private static final Color PUTIH = Color.WHITE;
    private static final Color TEKS = new Color(76, 65, 89);

    private static CardLayout cardLayout;
    private static JPanel konten;
    private static JButton tombolAktif;

    public static void main(String[] args) {
        Database.createTables();

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Dompet Deadline");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1200, 760);
            frame.setMinimumSize(new Dimension(950, 650));
            frame.setLocationRelativeTo(null);
            frame.getContentPane().setBackground(LATAR);

            JPanel utama = new JPanel(new BorderLayout());
            utama.setBackground(LATAR);

            // SIDEBAR
            JPanel sidebar = new JPanel();
            sidebar.setBackground(SIDEBAR);
            sidebar.setPreferredSize(new Dimension(225, 0));
            sidebar.setBorder(new EmptyBorder(25, 15, 20, 15));
            sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

            JLabel logo = new JLabel("Dompet Deadline");
            logo.setFont(new Font("SansSerif", Font.BOLD, 21));
            logo.setForeground(UNGU_TUA);
            logo.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel subjudul = new JLabel("PERSONAL FINANCE");
            subjudul.setFont(new Font("SansSerif", Font.PLAIN, 10));
            subjudul.setForeground(UNGU);
            subjudul.setAlignmentX(Component.LEFT_ALIGNMENT);

            sidebar.add(logo);
            sidebar.add(Box.createVerticalStrut(5));
            sidebar.add(subjudul);
            sidebar.add(Box.createVerticalStrut(40));

            JLabel labelMenu = new JLabel("MENU UTAMA");
            labelMenu.setFont(new Font("SansSerif", Font.BOLD, 11));
            labelMenu.setForeground(new Color(137, 119, 153));
            labelMenu.setAlignmentX(Component.LEFT_ALIGNMENT);

            sidebar.add(labelMenu);
            sidebar.add(Box.createVerticalStrut(12));

            // KONTEN HALAMAN
            cardLayout = new CardLayout();
            konten = new JPanel(cardLayout);
            konten.setBackground(LATAR);
            konten.setBorder(new EmptyBorder(20, 20, 20, 20));

            konten.add(new DashboardPanel(), "Dashboard");
            konten.add(new TransaksiPanel(), "Transaksi");
            konten.add(new TugasPanel(), "Tugas");
            konten.add(new KategoriPanel(), "Kategori");

            // TOMBOL SIDEBAR
            tambahMenu(sidebar, "Dashboard", "Dashboard", true);
            tambahMenu(sidebar, "Transaksi", "Transaksi", false);
            tambahMenu(sidebar, "Tugas", "Tugas", false);
            tambahMenu(sidebar, "Kategori", "Kategori", false);

            sidebar.add(Box.createVerticalGlue());

            JLabel footer = new JLabel("Dompet Deadline © 2026");
            footer.setFont(new Font("SansSerif", Font.PLAIN, 10));
            footer.setForeground(new Color(137, 119, 153));
            footer.setAlignmentX(Component.LEFT_ALIGNMENT);
            sidebar.add(footer);

            utama.add(sidebar, BorderLayout.WEST);
            utama.add(konten, BorderLayout.CENTER);

            frame.setContentPane(utama);
            frame.setVisible(true);

            PengingatDeadline.mulai(frame);
        });
    }

    private static void tambahMenu(
            JPanel sidebar,
            String teks,
            String halaman,
            boolean aktif
    ) {
        JButton tombol = new JButton(teks);
        tombol.setFont(new Font("SansSerif", Font.BOLD, 13));
        tombol.setHorizontalAlignment(SwingConstants.LEFT);
        tombol.setFocusPainted(false);
        tombol.setBorderPainted(false);
        tombol.setOpaque(true);
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tombol.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
        tombol.setAlignmentX(Component.LEFT_ALIGNMENT);
        tombol.setBorder(new EmptyBorder(10, 15, 10, 10));

        if (aktif) {
            tombolAktif = tombol;
            aturAktif(tombol);
        } else {
            aturTidakAktif(tombol);
        }

        tombol.addActionListener(e -> {
            if (tombolAktif != null) {
                aturTidakAktif(tombolAktif);
            }

            tombolAktif = tombol;
            aturAktif(tombol);

            cardLayout.show(konten, halaman);
        });

        sidebar.add(tombol);
        sidebar.add(Box.createVerticalStrut(8));
    }

    private static void aturAktif(JButton tombol) {
        tombol.setBackground(UNGU);
        tombol.setForeground(PUTIH);
    }

    private static void aturTidakAktif(JButton tombol) {
        tombol.setBackground(SIDEBAR);
        tombol.setForeground(TEKS);
    }
}