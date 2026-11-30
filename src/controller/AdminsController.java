package controller;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Admins;

public class AdminsController {
    private String lastError = "";
    public String getLastError() { 
        return lastError; 
    }

    public boolean cekLogin(String un, String pw) {
        return login(un, pw) != null;
    }

    public Admins login(String un, String pw) {
        String sql = "SELECT id_user, username, password, nama_lengkap, role FROM `user` WHERE username = ? AND password = ?";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, un);
                ps.setString(2, pw);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new Admins(
                            rs.getInt("id_user"), rs.getString("username"), rs.getString("password"),
                            rs.getString("nama_lengkap"), rs.getString("role")
                        );
                    }
                }
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
            System.out.println("Login gagal: " + e.getMessage());
        }
        return null;
    }

    public List<Admins> getAll() {
        List<Admins> list = new ArrayList<>();
        String sql = "SELECT id_user, username, password, nama_lengkap, role FROM `user` ORDER BY id_user ASC";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Admins(
                        rs.getInt("id_user"), rs.getString("username"), rs.getString("password"),
                        rs.getString("nama_lengkap"), rs.getString("role")
                    ));
                }
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
        }
        return list;
    }

    public boolean tambah(Admins adm) {
        String sql = "INSERT INTO `user` (username, password, nama_lengkap, role) VALUES (?, ?, ?, ?)";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, adm.getUsername());
                ps.setString(2, adm.getPassword());
                ps.setString(3, adm.getNamaLengkap());
                ps.setString(4, adm.getRole());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
            return false;
        }
    }

    public boolean ubah(Admins adm) {
        String sql = "UPDATE `user` SET username = ?, password = ?, nama_lengkap = ?, role = ? WHERE id_user = ?";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, adm.getUsername());
                ps.setString(2, adm.getPassword());
                ps.setString(3, adm.getNamaLengkap());
                ps.setString(4, adm.getRole());
                ps.setInt(5, adm.getId());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
            return false;
        }
    }

    public boolean hapus(int idUser) {
        String sql = "DELETE FROM `user` WHERE id_user = ?";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idUser);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
            return false;
        }
    }
}
