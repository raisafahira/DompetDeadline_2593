package com.dompetdeadline.service;

import com.dompetdeadline.model.Tugas;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PengingatDeadline {

    private static final TugasService tugasService = new TugasService();
    private static final Set<Integer> sudahDiingatkan = new HashSet<>();

    private static TrayIcon trayIcon;

    public static void mulai(JFrame frame) {
        siapkanTrayIcon();

        periksaDeadline(frame);

        Timer timer = new Timer(60000, e -> periksaDeadline(frame));
        timer.start();
    }

    private static void periksaDeadline(JFrame frame) {
        try {
            LocalDate hariIni = LocalDate.now();
            LocalDate batasDeadline = hariIni.plusDays(1);

            List<Tugas> tugasMendekatiDeadline = new ArrayList<>();

            for (Tugas tugas : tugasService.getAll()) {
                if (!tugas.isSelesai()
                        && tugas.getTenggat() != null
                        && !tugas.getTenggat().isBefore(hariIni)
                        && !tugas.getTenggat().isAfter(batasDeadline)
                        && !sudahDiingatkan.contains(tugas.getId())) {

                    tugasMendekatiDeadline.add(tugas);
                }
            }

            if (tugasMendekatiDeadline.isEmpty()) {
                return;
            }

            StringBuilder pesan = new StringBuilder();
            pesan.append("Tugas yang mendekati deadline:\n\n");

            for (Tugas tugas : tugasMendekatiDeadline) {
                pesan.append("- ")
                     .append(tugas.getJudul())
                     .append(" (")
                     .append(tugas.getTenggat())
                     .append(")\n");

                sudahDiingatkan.add(tugas.getId());
            }

            tampilkanNotifikasi(frame, pesan.toString());

        } catch (Exception e) {
            System.err.println("Gagal memeriksa deadline: " + e.getMessage());
        }
    }

    private static void siapkanTrayIcon() {
        if (!SystemTray.isSupported()) {
            return;
        }

        try {
            BufferedImage gambar = new BufferedImage(
                    16, 16, BufferedImage.TYPE_INT_ARGB
            );

            trayIcon = new TrayIcon(gambar, "Dompet Deadline");
            trayIcon.setImageAutoSize(true);

            SystemTray.getSystemTray().add(trayIcon);

        } catch (Exception e) {
            trayIcon = null;
        }
    }

    private static void tampilkanNotifikasi(JFrame frame, String pesan) {
        if (trayIcon != null) {
            trayIcon.displayMessage(
                    "Pengingat Deadline",
                    pesan,
                    TrayIcon.MessageType.INFO
            );
        } else {
            JOptionPane.showMessageDialog(
                    frame,
                    pesan,
                    "Pengingat Deadline",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}