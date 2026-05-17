package com.hastane.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class RandevuGUI {

    public JPanel getPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
                "ID","Hasta","Doktor","Tarih","Saat","Durum"
        });

        JTable table = new JTable(model);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(5,2));

        JTextField hasta = new JTextField();
        JTextField doktor = new JTextField();
        JTextField tarih = new JTextField();
        JTextField saat = new JTextField();

        JButton ekle = new JButton("Ekle");

        form.add(new JLabel("Hasta")); form.add(hasta);
        form.add(new JLabel("Doktor")); form.add(doktor);
        form.add(new JLabel("Tarih")); form.add(tarih);
        form.add(new JLabel("Saat")); form.add(saat);
        form.add(ekle);

        panel.add(form, BorderLayout.SOUTH);

        ekle.addActionListener(e -> {
            model.addRow(new Object[]{
                    1,
                    hasta.getText(),
                    doktor.getText(),
                    tarih.getText(),
                    saat.getText(),
                    "AKTİF"
            });
        });

        return panel;
    }
}