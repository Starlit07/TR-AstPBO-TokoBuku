package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Kategori;

public class KategoriController {
    private String lastError = "";
    public String getLastError() { 
        return lastError; 
    }

    public List<Kategori> getAll() {
        List<Kategori> list = new ArrayList<>();
        String sql = "SELECT id_kategori, nama_kategori FROM kategori ORDER BY id_kategori ASC";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Kategori(rs.getInt("id_kategori"), rs.getString("nama_kategori")));
                }
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
        }
        return list;
    }

    public boolean tambah(Kategori k) {
        String sql = "INSERT INTO kategori (nama_kategori) VALUES (?)";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, k.getNamaKategori());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
            return false;
        }
    }

    public boolean ubah(Kategori k) {
        String sql = "UPDATE kategori SET nama_kategori = ? WHERE id_kategori = ?";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, k.getNamaKategori());
                ps.setInt(2, k.getIdKategori());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
            return false;
        }
    }

    public boolean hapus(int idKategori) {
        String sql = "DELETE FROM kategori WHERE id_kategori = ?";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idKategori);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
            return false;
        }
    }
}
