package com.hastane.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.*;

public class ModernRandevuGUI {

    JFrame frame;
    Map<String, Set<String>> doluSaatler = new HashMap<>();
    JPanel main;

    public ModernRandevuGUI() {
        frame = new JFrame("FİB - MEDİCANA");
        frame.setSize(1100, 750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        main = new JPanel(new BorderLayout());
        main.setBackground(new Color(245, 247, 250));

        // --- ÜST PANEL (TOP BAR) ---
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(new Color(0, 102, 204));
        top.setPreferredSize(new Dimension(1100, 70));
        top.setBorder(new EmptyBorder(0, 20, 0, 20));

        // LOGO KISMI
        JPanel logoTitlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        logoTitlePanel.setOpaque(false);

        try {
            // Logo yükleme
            ImageIcon icon = new ImageIcon(getClass().getResource("/logo.png"));
            Image img = icon.getImage().getScaledInstance(45, 45, Image.SCALE_SMOOTH);
            logoTitlePanel.add(new JLabel(new ImageIcon(img)));
        } catch (Exception e) {
            System.out.println("Logo bulunamadı, metin olarak devam ediliyor.");
        }

        JLabel title = new JLabel("FİB - Merkezi Randevu Sistemi");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        logoTitlePanel.add(title);
        top.add(logoTitlePanel, BorderLayout.WEST);

        // AYARLAR MENÜSÜ
        JButton btnAyar = new JButton("⚙");
        btnAyar.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        btnAyar.setForeground(Color.WHITE);
        btnAyar.setContentAreaFilled(false);
        btnAyar.setBorderPainted(false);
        btnAyar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPopupMenu settingsMenu = new JPopupMenu();
        JMenuItem itemTema = new JMenuItem("Tema Değiştir");
        JMenuItem itemHakkinda = new JMenuItem("Hakkında");
        JMenuItem itemCikis = new JMenuItem("Çıkış Yap");

        itemTema.addActionListener(e -> {
            if (main.getBackground().equals(new Color(245, 247, 250))) {
                main.setBackground(new Color(45, 52, 54));
            } else {
                main.setBackground(new Color(245, 247, 250));
            }
            main.repaint();
        });

        itemHakkinda.addActionListener(e ->
                JOptionPane.showMessageDialog(frame, "FİB MHRS Sistemi\nSürüm: 1.0\nProgramcı: Funda Akci")
        );

        itemCikis.addActionListener(e -> System.exit(0));

        settingsMenu.add(itemTema);
        settingsMenu.add(itemHakkinda);
        settingsMenu.addSeparator();
        settingsMenu.add(itemCikis);

        btnAyar.addActionListener(e -> settingsMenu.show(btnAyar, 0, btnAyar.getHeight()));
        top.add(btnAyar, BorderLayout.EAST);

        main.add(top, BorderLayout.NORTH);

        // --- MERKEZİ PANEL (FORM VE RANDEVU KARTI) ---
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1),
                new EmptyBorder(30, 40, 30, 40)
        ));

        // Form Elemanları
        String[] iller = {"İstanbul", "Ankara", "İzmir", "Tekirdağ", "Kırklareli"};
        String[] hastaneler = {"Şehir Hastanesi", "Devlet Hastanesi"};
        String[] bolumler = {"Dahiliye", "Kardiyoloji", "Gastroenteroloji", "Göz", "Beyin ve Sinir Cerrahisi"};
        String[] doktorlar = {"Dr. Ahmet", "Dr. Ayşe", "Dr. Deniz"};

        JComboBox<String> cmbIl = createStyledCombo(iller);
        JComboBox<String> cmbHastane = createStyledCombo(hastaneler);
        JComboBox<String> cmbBolum = createStyledCombo(bolumler);
        JComboBox<String> cmbDoktor = createStyledCombo(doktorlar);
        JTextField txtTarih = new JTextField("2026-05-01");
        txtTarih.setMaximumSize(new Dimension(400, 35));

        addFormRow(card, "İl:", cmbIl);
        addFormRow(card, "Hastane:", cmbHastane);
        addFormRow(card, "Bölüm:", cmbBolum);
        addFormRow(card, "Doktor:", cmbDoktor);
        addFormRow(card, "Tarih:", txtTarih);

        card.add(Box.createVerticalStrut(20));

        // Saat Seçimi
        JPanel saatContainer = new JPanel(new GridLayout(3, 4, 10, 10));
        saatContainer.setBackground(Color.WHITE);
        saatContainer.setMaximumSize(new Dimension(450, 150));

        String[] saatler = {"09:00", "09:30", "10:00", "10:30", "11:00", "11:30", "13:00", "13:30", "14:00", "14:30", "15:00", "15:30"};
        Map<String, JToggleButton> saatButonlari = new HashMap<>();
        ButtonGroup group = new ButtonGroup();

        for (String s : saatler) {
            JToggleButton btn = new JToggleButton(s);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            btn.setFocusPainted(false);
            btn.setBackground(new Color(240, 240, 240));
            btn.addActionListener(e -> {
                for (JToggleButton b : saatButonlari.values()) {
                    if (b.isEnabled()) b.setBackground(new Color(240, 240, 240));
                }
                btn.setBackground(new Color(0, 102, 204));
                btn.setForeground(Color.WHITE);
            });
            group.add(btn);
            saatContainer.add(btn);
            saatButonlari.put(s, btn);
        }
        card.add(saatContainer);
        card.add(Box.createVerticalStrut(30));

        // Randevu Al Butonu
        JButton btnAl = new JButton("RANDEVU AL");
        btnAl.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAl.setMaximumSize(new Dimension(300, 45));
        btnAl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAl.setBackground(new Color(0, 102, 204));
        btnAl.setForeground(Color.WHITE);
        btnAl.setOpaque(true);
        btnAl.setBorderPainted(false);
        btnAl.setContentAreaFilled(true); // Görünürlük için kritik

        btnAl.addActionListener(e -> {
            String secilen = null;
            for (String s : saatler) {
                if (saatButonlari.get(s).isSelected()) secilen = s;
            }
            if (secilen == null) {
                JOptionPane.showMessageDialog(frame, "Lütfen saat seçin!");
                return;
            }
            JOptionPane.showMessageDialog(frame, "Randevu Alındı!");
        });

        card.add(btnAl);
        centerWrapper.add(card); // Kartı merkeze ekle
        main.add(centerWrapper, BorderLayout.CENTER);

        frame.setContentPane(main);
        frame.setVisible(true);
    }

    private void addFormRow(JPanel parent, String text, JComponent comp) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(450, 35));
        JLabel lbl = new JLabel(text);
        lbl.setPreferredSize(new Dimension(100, 30));
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        row.add(lbl, BorderLayout.WEST);
        row.add(comp, BorderLayout.CENTER);
        parent.add(row);
        parent.add(Box.createVerticalStrut(10));
    }

    private JComboBox<String> createStyledCombo(String[] items) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setBackground(Color.WHITE);
        return cb;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ModernRandevuGUI::new);
    }
}