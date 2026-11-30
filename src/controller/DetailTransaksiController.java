package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.DetailTransaksi;

public class DetailTransaksiController {
    private String lastError = "";
    public String getLastError() { 
        return lastError; 
    }

    public void insert(Connection conn, DetailTransaksi dt) throws SQLException {
        String sql = "INSERT INTO detail_transaksi (id_transaksi, id_barang, jumlah, harga_satuan, subtotal) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, dt.getIdTransaksi());
            ps.setInt(2, dt.getIdBarang());
            ps.setInt(3, dt.getJumlah());
            ps.setDouble(4, dt.getHargaSatuan());
            ps.setDouble(5, dt.getSubTotal());
            ps.executeUpdate();
        }
    }

    public List<DetailTransaksi> getByTransaksiId(int idTransaksi) {
        List<DetailTransaksi> list = new ArrayList<>();
        String sql = "SELECT dt.id_detail, dt.id_transaksi, dt.id_barang, b.kode_barang, b.nama_barang, "
                   + "dt.jumlah, dt.harga_satuan, dt.subtotal "
                   + "FROM detail_transaksi dt JOIN barang b ON dt.id_barang = b.id_barang "
                   + "WHERE dt.id_transaksi = ? ORDER BY dt.id_detail ASC";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idTransaksi);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        DetailTransaksi dt = new DetailTransaksi(
                            rs.getInt("id_detail"), rs.getInt("id_transaksi"), rs.getInt("id_barang"),
                            rs.getInt("jumlah"), rs.getDouble("harga_satuan"), rs.getDouble("subtotal")
                        );
                        dt.setKodeBarang(rs.getString("kode_barang"));
                        dt.setNamaBarang(rs.getString("nama_barang"));
                        list.add(dt);
                    }
                }
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
        }
        return list;
    }
}
