package controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class Koneksi {
    public static Connection con;
    public static Statement stm;
    
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/kasir_db?useSSL=false&serverTimezone=Asia/Jakarta&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "";
    
    public void config(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            if (con == null || con.isClosed()) {
                con = DriverManager.getConnection(URL, USER, PASS);
            }
            stm = con.createStatement();
            System.out.println("Koneksi berhasil...");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Koneksi gagal...");
            System.out.println(e.getMessage());
        }
    }
    
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL tidak ditemukan: " + e.getMessage(), e);
        }
        if (con == null || con.isClosed()) {
            con = DriverManager.getConnection(URL, USER, PASS);
        }
        return con;
    }
    
    public static void main(String[] args) {
        Koneksi koneksi = new Koneksi();
        koneksi.config();
    }
}

