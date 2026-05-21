/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cattycare.controller;

import cattycare.view.CattyCareView;
import cattycare.model.PenitipanDAO;
import cattycare.model.Penitipan;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class CattyCareController {

    private CattyCareView view;
    private PenitipanDAO dao;

    public CattyCareController(CattyCareView view, PenitipanDAO dao) {
        this.view = view;
        this.dao = dao;

        loadTableData(); // Muat data awal

        // Action Listener Tombol Tambah
        view.btnTambah.addActionListener(e -> {
            try {
                Penitipan penitipan = getPenitipanFromInput();
                dao.insertPenitipan(penitipan);
                loadTableData();
                clearFields();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Input tidak valid! Pastikan angka diisi dengan benar.");
            }
        });

        // Action Listener Tombol Update
        view.btnUpdate.addActionListener(e -> {
            int selectedRow = view.table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(view, "Pilih baris yang ingin diupdate terlebih dahulu!");
                return;
            }
            try {
                String oldNamaPemilik = view.table.getValueAt(selectedRow, 0).toString();
                Penitipan penitipan = getPenitipanFromInput();
                dao.updatePenitipan(penitipan, oldNamaPemilik);
                loadTableData();
                clearFields();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Input tidak valid!");
            }
        });

        // Action Listener Tombol Delete
        view.btnDelete.addActionListener(e -> {
            int selectedRow = view.table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(view, "Pilih baris yang ingin dihapus terlebih dahulu!");
                return;
            }
            String namaPemilik = view.table.getValueAt(selectedRow, 0).toString();
            int confirm = JOptionPane.showConfirmDialog(view, "Yakin hapus buku " + namaPemilik + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dao.deletePenitipan(namaPemilik);
                loadTableData();
                clearFields();
            }
        });

        // Action Listener Tombol Clear
        view.btnClear.addActionListener(e -> clearFields());

        // Mouse Listener untuk Table (Klik baris, isi ke form)
        view.table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = view.table.getSelectedRow();
                view.tfNamaPemilik.setText(view.table.getValueAt(row, 0).toString());
                view.tfNamaKucing.setText(view.table.getValueAt(row, 1).toString());
                view.tfNomorTelepon.setText(view.table.getValueAt(row, 2).toString());
                view.tfLamaPenitipan.setText(view.table.getValueAt(row, 3).toString());
            }
        });
    }

    // Helper untuk mengambil input form
    private Penitipan getPenitipanFromInput() {
        
        String namaPemilik = view.tfNamaPemilik.getText();
        String namaKucing = view.tfNamaKucing.getText();
        String nomorTelepon = view.tfNomorTelepon.getText();
        int lamaPenitipan = Integer.parseInt(view.tfLamaPenitipan.getText());
        return new Penitipan(namaPemilik, namaKucing, nomorTelepon, lamaPenitipan);
    }

    // Helper untuk me-refresh data tabel
    private void loadTableData() {
        DefaultTableModel model = view.tableModel;
//        DefaultTableModel model = (DefaultTableModel) view.table.getModel();
        model.setRowCount(0);
        List<Penitipan> penitipans = dao.getAllPenitipan();
        for (Penitipan p : penitipans) {
            model.addRow(new Object[]{
                p.getNamaPemilik(), p.getNamaKucing(), p.getNomorTelepon(),
                p.getLamaPenitipan(), p.getBiaya()
            });
        }
    }
    // Helper untuk me-refresh data tabel menggunakan Custom ModelTableBuku
//    private void loadTableData() {
//        // 1. Ambil data dari database
//        List<Book> books = dao.getAllBooks();
//        
//        // 2. Masukkan ke dalam TestModelTableBuku buatan kita
//        TestModelTableBuku tableModel = new TestModelTableBuku(books);
//        
//        // 3. Pasang model tersebut ke JTable yang ada di View
//        view.table.setModel(tableModel);
//    }

    // Helper untuk mengosongkan textfield
    private void clearFields() {
        view.tfNamaPemilik.setText("");
        view.tfNamaKucing.setText("");
        view.tfNomorTelepon.setText("");
        view.tfLamaPenitipan.setText("");
        view.table.clearSelection();
    }
}
