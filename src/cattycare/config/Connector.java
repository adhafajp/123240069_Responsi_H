/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cattycare.config;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author adhaf
 */
public class Connector {
    private static Connection conn;
    public static Connection getConnection() {
        if (conn == null) {
            try{
                String url = "jdbc:mysql://localhost:3306/cattycare";
                String user = "root";
                String pass = "";
                conn = DriverManager.getConnection(url, user, pass);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Koneksi Database Gagal: " + e.getMessage());
            }
        }
        return conn;
    }
}
