package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Pembayaran;

public class PembayaranController {
    private String lastError = "";
    public String getLastError() { 
        return lastError; 
    }

    public void insert(Connection conn, Pembayaran p) throws SQLException {
        String sql = "INSERT INTO pembayaran (id_transaksi, metode_pembayaran, jumlah_bayar, kembalian) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getIdTransaksi());
            ps.setString(2, p.getMetodePembayaran());
            ps.setDouble(3, p.getJumlahBayar());
            ps.setDouble(4, p.getKembalian());
            ps.executeUpdate();
        }
    }

    public Pembayaran getByTransaksiId(int idTransaksi) {
        String sql = "SELECT id_pembayaran, id_transaksi, metode_pembayaran, jumlah_bayar, kembalian, tanggal_bayar "
                   + "FROM pembayaran WHERE id_transaksi = ? LIMIT 1";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idTransaksi);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        Pembayaran p = new Pembayaran(
                            rs.getInt("id_pembayaran"), rs.getInt("id_transaksi"),
                            rs.getString("metode_pembayaran"), rs.getDouble("jumlah_bayar"), rs.getDouble("kembalian")
                        );
                        p.setTanggalBayar(rs.getTimestamp("tanggal_bayar"));
                        return p;
                    }
                }
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
        }
        return null;
    }
}
