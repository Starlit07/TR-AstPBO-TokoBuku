package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.DetailPengembalian;
import model.Pengembalian;

public class PengembalianController {
    private String lastError = "";
    private final BarangController barangController = new BarangController();
    private final DetailPengembalianController detailController = new DetailPengembalianController();

    public String getLastError() { 
        return lastError; 
    }

    public boolean prosesPengembalian(Pengembalian pengembalian, List<DetailPengembalian> details) {
        if (details == null || details.isEmpty()) {
            lastError = "Pilih minimal satu barang untuk dikembalikan.";
            return false;
        }
        Connection conn = null;
        try {
            conn = Koneksi.getConnection();
            conn.setAutoCommit(false);

            String sql = "INSERT INTO pengembalian (id_transaksi, id_user, alasan, total_pengembalian) VALUES (?, ?, ?, ?)";
            int generatedId;
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, pengembalian.getIdTransaksi());
                ps.setInt(2, pengembalian.getIdUser());
                ps.setString(3, pengembalian.getAlasan());
                ps.setDouble(4, pengembalian.getTotalPengembalian());
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (!keys.next()) throw new SQLException("Gagal mendapatkan ID pengembalian.");
                    generatedId = keys.getInt(1);
                }
            }

            pengembalian.setIdPengembalian(generatedId);
            for (DetailPengembalian dp : details) {
                dp.setIdPengembalian(generatedId);
                detailController.insert(conn, dp);
                barangController.tambahStok(conn, dp.getIdBarang(), dp.getJumlah());
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            lastError = e.getMessage();
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ignored) {}
            }
            return false;
        } finally {
            if (conn != null) {
                try { conn.setAutoCommit(true); } catch (SQLException ignored) {}
            }
        }
    }

    public List<Pengembalian> getAll() {
        List<Pengembalian> list = new ArrayList<>();
        String sql = "SELECT p.id_pengembalian, p.id_transaksi, t.kode_transaksi, p.id_user, u.nama_lengkap, "
                   + "p.tanggal_pengembalian, p.alasan, p.total_pengembalian "
                   + "FROM pengembalian p "
                   + "JOIN transaksi t ON p.id_transaksi = t.id_transaksi "
                   + "JOIN `user` u ON p.id_user = u.id_user "
                   + "ORDER BY p.tanggal_pengembalian DESC";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pengembalian p = new Pengembalian(
                        rs.getInt("id_pengembalian"), rs.getInt("id_transaksi"), rs.getInt("id_user"),
                        rs.getTimestamp("tanggal_pengembalian"), rs.getString("alasan"), rs.getDouble("total_pengembalian")
                    );
                    p.setKodeTransaksi(rs.getString("kode_transaksi"));
                    p.setNamaKasir(rs.getString("nama_lengkap"));
                    list.add(p);
                }
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
        }
        return list;
    }
}
