
package stopwatch;
import java.awt.*;
import javax.swing.*;

public class Stopwatch {
    static int toplamSaniye = 0;
    static int kayitSayisi = 0;

    public static void main(String[] args) {
        JFrame f = new JFrame("Stopwatch");
        f.setLayout(new BorderLayout(10, 10));

        // 1. BİLEŞENLER (Display, Butonlar, JTextArea)
        JLabel lblSure = new JLabel("00:00", SwingConstants.CENTER);
        lblSure.setFont(new Font("Arial", Font.BOLD, 36));

        JButton btnStart   = new JButton("Start");
        JButton btnStop    = new JButton("Stop");
        JButton btnRecord  = new JButton("Record");
        JButton btnRestart = new JButton("Restart");

        JPanel butonPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        butonPanel.add(btnStart);
        butonPanel.add(btnStop);
        butonPanel.add(btnRecord);
        butonPanel.add(btnRestart);

        JTextArea taKayitlar = new JTextArea(5, 15);
        taKayitlar.setEditable(false);

        // 2. ZAMAN MOTORU (Her 1000 ms = 1 saniyede bir çalışır)
        Timer timer = new Timer(1000, e -> {
            toplamSaniye++;

            int dk = toplamSaniye / 60;
            int sn = toplamSaniye % 60;

            String dkMetin;
            String snMetin;

            if (dk < 10) {
                dkMetin = "0" + dk;
            } else {
                dkMetin = "" + dk;
            }

            if (sn < 10) {
                snMetin = "0" + sn;
            } else {
                snMetin = "" + sn;
            }

            lblSure.setText(dkMetin + ":" + snMetin);
        });

        // 3. BUTON KONTROLLERİ
        btnStart.addActionListener(e -> {
            if (!timer.isRunning()) { // Üst üste tıklamada hız bozulmasın
                timer.start();
            }
        });

        btnStop.addActionListener(e -> timer.stop());

        btnRecord.addActionListener(e -> {
            kayitSayisi++;
            taKayitlar.append(kayitSayisi + " " + lblSure.getText() + "\n");
        });

        btnRestart.addActionListener(e -> {
            toplamSaniye = 0;
            kayitSayisi = 0;
            lblSure.setText("00:00");
            taKayitlar.setText("");
            timer.restart(); // Beklemeden hemen sıfırdan saymaya başlar
        });

        // 4. PENCEREYE YERLEŞTİRME
        f.add(lblSure, BorderLayout.WEST);
        f.add(butonPanel, BorderLayout.CENTER);
        f.add(new JScrollPane(taKayitlar), BorderLayout.SOUTH);

        f.setSize(420, 260);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}

