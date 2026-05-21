package cattycare.view;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CattyCareView extends JFrame {

    public JTable table;
    public DefaultTableModel tableModel;

    public JTextField tfNamaPemilik, tfNamaKucing, tfNomorTelepon, tfLamaPenitipan;
    public JButton btnTambah, btnUpdate, btnDelete, btnClear;

    public CattyCareView() {
        setTitle("Aplikasi Penitipan Kucing");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Tabel setup
        String[] columns = {"Nama Pemilik", "Nama Kucing", "Nomor Telepon", "Lama Penitipan (Hari)", "Biaya"};
        tableModel = new DefaultTableModel(columns, 0); //
        table = new JTable(tableModel); //
//        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 20, 500, 400);
        add(scrollPane);

        // Form setup
        int xLabel = 540, xField = 630, y = 20, width = 130, height = 25;

        addLabelAndField("Nama Pemilik", xLabel, y, xField, tfNamaPemilik = new JTextField());
        addLabelAndField("Nama Kucing", xLabel, y += 40, xField, tfNamaKucing = new JTextField());
        addLabelAndField("Nomor Telepon", xLabel, y += 40, xField, tfNomorTelepon = new JTextField());
        addLabelAndField("Lama Penitipan (Hari)", xLabel, y += 40, xField, tfLamaPenitipan = new JTextField());

        // Buttons
        y += 50;
        btnTambah = new JButton("Tambah");
        btnTambah.setBounds(540, y, 90, 30);
        add(btnTambah);
        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(650, y, 90, 30);
        add(btnUpdate);

        y += 40;
        btnDelete = new JButton("Delete");
        btnDelete.setBounds(540, y, 90, 30);
        add(btnDelete);
        btnClear = new JButton("Clear");
        btnClear.setBounds(650, y, 90, 30);
        add(btnClear);
    }

    private void addLabelAndField(String text, int x1, int y, int x2, JTextField field) {
        JLabel label = new JLabel(text);
        label.setBounds(x1, y, 90, 25);
        add(label);
        field.setBounds(x2, y, 110, 25);
        add(field);
    }
}

