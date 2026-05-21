/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cattycare.model;

import cattycare.model.Penitipan;
import cattycare.config.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class PenitipanDAO implements PenitipanOperations {

    private Connection conn = Connector.getConnection();

    @Override
    public void insertPenitipan(Penitipan penitipan) {
        String query = "INSERT INTO penitipan(nama_pemilik, nama_kucing, nomor_telepon, lama_penitipan, biaya) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(query)) {
//            pst.setInt(1, penitipan.getId() + 1);
            pst.setString(1, penitipan.getNamaPemilik());
            pst.setString(2, penitipan.getNamaKucing());
            pst.setString(3, penitipan.getNomorTelepon());
            pst.setInt(4, penitipan.getLamaPenitipan());
            pst.setInt(5, penitipan.getBiaya());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Buku Berhasil Ditambahkan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Menambah Data: " + e.getMessage());
        }
    }

    @Override
    public void updatePenitipan(Penitipan penitipan, String oldNamaPemilik) {
        String query = "UPDATE penitipan SET nama_pemilik=?, nama_kucing=?, nomor_telepon=?, lama_penitipan=?, biaya=? WHERE nama_pemilik=?";
        try (PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, penitipan.getNamaPemilik());
            pst.setString(2, penitipan.getNamaKucing());
            pst.setString(3, penitipan.getNomorTelepon());
            pst.setInt(4, penitipan.getLamaPenitipan());
            pst.setInt(5, penitipan.getBiaya());
            pst.setString(6, oldNamaPemilik);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Penitipan Berhasil Diupdate");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Update Data: " + e.getMessage());
        }
    }

    @Override
    public void deletePenitipan(String namaPemilik) {
        String query = "DELETE FROM penitipan WHERE nama_pemilik=?";
        try (PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, namaPemilik);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Buku Berhasil Dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Hapus Data: " + e.getMessage());
        }
    }

    @Override
    public List<Penitipan> getAllPenitipan() {
        List<Penitipan> list = new ArrayList<>();
        String query = "SELECT * FROM penitipan";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                list.add(new Penitipan(rs.getString("nama_pemilik"), rs.getString("nama_kucing"), rs.getString("nomor_telepon"),
                        rs.getInt("lama_penitipan"), rs.getInt("biaya")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
