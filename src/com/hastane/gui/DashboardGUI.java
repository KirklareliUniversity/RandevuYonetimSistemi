package com.hastane.gui;

import javax.swing.*;
import java.awt.*;

public class DashboardGUI {

    private JFrame frame;

    public DashboardGUI() {

        frame = new JFrame("FİB - Dashboard");
        frame.setSize(1200, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel menu = new JPanel();
        menu.setLayout(new GridLayout(5, 1, 10, 10));
        menu.setBackground(new Color(0, 102, 204));
        menu.setPreferredSize(new Dimension(200, 700));

        JButton btnRandevu = new JButton("Randevu");
        JButton btnDoktor = new JButton("Doktorlar");
        JButton btnHasta = new JButton("Hastalar");
        JButton btnAyar = new JButton("Ayarlar");
        JButton btnCikis = new JButton("Çıkış");

        JButton[] btns = {btnRandevu, btnDoktor, btnHasta, btnAyar, btnCikis};

        for (JButton b : btns) {
            b.setBackground(Color.WHITE);
            b.setFocusPainted(false);
        }

        menu.add(btnRandevu);
        menu.add(btnDoktor);
        menu.add(btnHasta);
        menu.add(btnAyar);
        menu.add(btnCikis);

        frame.add(menu, BorderLayout.WEST);

        JPanel center = new JPanel();
        center.setLayout(new BorderLayout());

        JLabel welcome = new JLabel("FİB Sistemine Hoşgeldiniz", SwingConstants.CENTER);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 22));

        center.add(welcome, BorderLayout.CENTER);

        frame.add(center, BorderLayout.CENTER);

        btnCikis.addActionListener(e -> System.exit(0));

        btnRandevu.addActionListener(e -> {
            new ModernRandevuGUI();
        });

        frame.setVisible(true);
    }
}