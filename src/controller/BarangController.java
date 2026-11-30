package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Barang;

public class BarangController {
    private String lastError = "";
    public String getLastError() { 
        return lastError; 
    }

    public List<Barang> getAll() { 
        return cariBarang(""); 
    }
    
    public boolean tambah(Barang b) {
        String sql = "INSERT INTO barang (kode_barang, nama_barang, id_kategori, harga, stok) VALUES (?, ?, ?, ?, ?)";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, b.getKodeBarang());
                ps.setString(2, b.getNamaBarang());
                ps.setInt(3, b.getIdKategori());
                ps.setDouble(4, b.getHarga());
                ps.setInt(5, b.getStok());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
            return false;
        }
    }

    public boolean ubah(Barang b) {
        String sql = "UPDATE barang SET kode_barang = ?, nama_barang = ?, id_kategori = ?, harga = ?, stok = ? WHERE id_barang = ?";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, b.getKodeBarang());
                ps.setString(2, b.getNamaBarang());
                ps.setInt(3, b.getIdKategori());
                ps.setDouble(4, b.getHarga());
                ps.setInt(5, b.getStok());
                ps.setInt(6, b.getIdBarang());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
            return false;
        }
    }

    public boolean hapus(int idBarang) {
        String sql = "DELETE FROM barang WHERE id_barang = ?";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idBarang);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
            return false;
        }
    }
    
    public boolean tambahStok(Connection conn, int idBarang, int jumlah) throws SQLException {
            String sql = "UPDATE barang SET stok = stok + ? WHERE id_barang = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, jumlah);
                ps.setInt(2, idBarang);
                return ps.executeUpdate() > 0;
            }
        }
    
    public boolean kurangiStok(Connection conn, int idBarang, int jumlah) throws SQLException {
        String sql = "UPDATE barang SET stok = stok - ? WHERE id_barang = ? AND stok >= ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, jumlah);
            ps.setInt(2, idBarang);
            ps.setInt(3, jumlah);
            return ps.executeUpdate() > 0;
        }
    }

    public String generateKodeBarang() {
        String sql = "SELECT COUNT(*) + 1 AS next_num FROM barang";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return String.format("BRG%03d", rs.getInt("next_num"));
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
        }
        return "BRG001";
    }

    public List<Barang> cariBarang(String keyword) {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT b.id_barang, b.kode_barang, b.nama_barang, b.id_kategori, k.nama_kategori, b.harga, b.stok "
                   + "FROM barang b JOIN kategori k ON b.id_kategori = k.id_kategori "
                   + "WHERE b.kode_barang LIKE ? OR b.nama_barang LIKE ? OR k.nama_kategori LIKE ? "
                   + "ORDER BY b.id_barang ASC";
        String pattern = "%" + keyword.trim() + "%";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, pattern);
                ps.setString(2, pattern);
                ps.setString(3, pattern);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
        }
        return list;
    }

    public Barang getById(int idBarang) {
        String sql = "SELECT b.id_barang, b.kode_barang, b.nama_barang, b.id_kategori, k.nama_kategori, b.harga, b.stok "
                   + "FROM barang b JOIN kategori k ON b.id_kategori = k.id_kategori WHERE b.id_barang = ?";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idBarang);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
        }
        return null;
    }
    
    private Barang mapRow(ResultSet rs) throws SQLException {
        return new Barang(
            rs.getInt("id_barang"), rs.getString("kode_barang"), rs.getString("nama_barang"),
            rs.getInt("id_kategori"), rs.getString("nama_kategori"),
            rs.getDouble("harga"), rs.getInt("stok")
        );
    }
}
