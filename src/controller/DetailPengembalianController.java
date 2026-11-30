package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.DetailPengembalian;

public class DetailPengembalianController {
    private String lastError = "";
    public String getLastError() { 
        return lastError; 
    }

    public void insert(Connection conn, DetailPengembalian dp) throws SQLException {
        String sql = "INSERT INTO detail_pengembalian (id_pengembalian, id_detail, jumlah, subtotal) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, dp.getIdPengembalian());
            ps.setInt(2, dp.getIdDetail());
            ps.setInt(3, dp.getJumlah());
            ps.setDouble(4, dp.getSubTotal());
            ps.executeUpdate();
        }
    }

    public List<DetailPengembalian> getByPengembalianId(int idPengembalian) {
        List<DetailPengembalian> list = new ArrayList<>();
        String sql = "SELECT dp.id_detail_pengembalian, dp.id_pengembalian, dp.id_detail, "
                   + "dt.id_barang, b.nama_barang, dp.jumlah, dp.subtotal "
                   + "FROM detail_pengembalian dp "
                   + "JOIN detail_transaksi dt ON dp.id_detail = dt.id_detail "
                   + "JOIN barang b ON dt.id_barang = b.id_barang "
                   + "WHERE dp.id_pengembalian = ?";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idPengembalian);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        DetailPengembalian dp = new DetailPengembalian(
                            rs.getInt("id_detail_pengembalian"), rs.getInt("id_pengembalian"),
                            rs.getInt("id_detail"), rs.getInt("jumlah"), rs.getDouble("subtotal")
                        );
                        dp.setIdBarang(rs.getInt("id_barang"));
                        dp.setNamaBarang(rs.getString("nama_barang"));
                        list.add(dp);
                    }
                }
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
        }
        return list;
    }
}
