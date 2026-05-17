package com.hastane.gui;
import com.hastane.gui.ModernRandevuGUI;
import javax.swing.*;
import java.awt.*;

public class LoginGUI {

    public LoginGUI() {

        JFrame frame = new JFrame("FİB Giriş");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(33,37,41));
        panel.setLayout(null);

        JLabel logo = new JLabel("FİB");
        logo.setBounds(160, 40, 100, 50);
        logo.setFont(new Font("Arial", Font.BOLD, 30));
        logo.setForeground(Color.WHITE);
        panel.add(logo);

        JLabel lblTc = new JLabel("TC Kimlik");
        lblTc.setForeground(Color.WHITE);
        lblTc.setBounds(50, 130, 100, 20);
        panel.add(lblTc);

        JTextField txtTc = new JTextField();
        txtTc.setBounds(50, 155, 300, 35);
        txtTc.setBackground(new Color(52,58,64));
        txtTc.setForeground(Color.WHITE);
        txtTc.setCaretColor(Color.WHITE);
        panel.add(txtTc);

        JLabel lblSifre = new JLabel("Şifre");
        lblSifre.setForeground(Color.WHITE);
        lblSifre.setBounds(50, 210, 100, 20);
        panel.add(lblSifre);

        JPasswordField txtSifre = new JPasswordField();
        txtSifre.setBounds(50, 235, 300, 35);
        txtSifre.setBackground(new Color(52,58,64));
        txtSifre.setForeground(Color.WHITE);
        txtSifre.setCaretColor(Color.WHITE);
        panel.add(txtSifre);

        JButton btnLogin = new JButton("Giriş Yap");
        btnLogin.setBounds(50, 300, 300, 40);
        btnLogin.setBackground(new Color(0,123,255));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setOpaque(true);
        btnLogin.setBorderPainted(false);
        panel.add(btnLogin);

        btnLogin.addActionListener(e -> {

            String tc = txtTc.getText().trim();
            String sifre = new String(txtSifre.getPassword()).trim();

            if(tc.equals("123") && sifre.equals("123")){
                frame.dispose();

                SwingUtilities.invokeLater(() -> {
                    new ModernRandevuGUI();
                });

            } else {
                JOptionPane.showMessageDialog(frame, "Hatalı giriş!");
            }
        });

        frame.add(panel);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new LoginGUI();
    }
}