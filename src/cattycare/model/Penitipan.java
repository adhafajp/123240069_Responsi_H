/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cattycare.model;

import cattycare.config.Connector;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class Penitipan {

    // Variabel private (Encapsulation)
    private int id;
    private String namaPemilik;
    private String namaKucing;
    private String nomorTelepon;
    private int lamaPenitipan;
    private int biaya;

    // Constructor
    public Penitipan(String namaPemilik, String namaKucing, String nomorTelepon, int lamaPenitipan) {
        this.namaPemilik = namaPemilik;
        this.namaKucing = namaKucing;
        this.nomorTelepon = nomorTelepon;
        this.lamaPenitipan = lamaPenitipan;
        calculateBiaya(lamaPenitipan);
    }

    // Constructor untuk mengambil dari DB
    public Penitipan(int id, String namaPemilik, String namaKucing, String nomorTelepon, int lamaPenitipan, int biaya) {
        this.id = id;
        this.namaPemilik = namaPemilik;
        this.namaKucing = namaKucing;
        this.nomorTelepon = nomorTelepon;
        this.lamaPenitipan = lamaPenitipan;
        this.biaya = biaya;
    }
    
    public Penitipan(String namaPemilik, String namaKucing, String nomorTelepon, int lamaPenitipan, int biaya) {
        this.namaPemilik = namaPemilik;
        this.namaKucing = namaKucing;
        this.nomorTelepon = nomorTelepon;
        this.lamaPenitipan = lamaPenitipan;
        this.biaya = biaya;
    }

    // Method menghitung biaya
    private void calculateBiaya(int lamaPenitipan) {
        if (lamaPenitipan <= 2) {
            this.biaya = lamaPenitipan * 40000;
        }
        if (lamaPenitipan > 2) {
            this.biaya = (80000) + lamaPenitipan * 30000;
        }
    }

    // Getter dan Setter
    public int getId() {
//        Connection conn = Connector.getConnection();
//        String query = "SELECT * FROM penitipan";
//        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(query)) {
//            if(rs.last()) {
//                return rs.getInt("id");
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
        return id;
    }
    
    public String getNamaPemilik() {
        return namaPemilik;
    }

    public String getNamaKucing() {
        return namaKucing;
    }

    public String getNomorTelepon() {
        return nomorTelepon;
    }

    public int getLamaPenitipan() {
        return lamaPenitipan;
    }

    public int getBiaya() {
        return biaya;
    }
}

