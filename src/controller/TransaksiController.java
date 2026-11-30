package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import model.DetailTransaksi;
import model.Pembayaran;
import model.Transaksi;

public class TransaksiController {
    private String lastError = "";
    private final BarangController barangController = new BarangController();
    private final DetailTransaksiController detailController = new DetailTransaksiController();
    private final PembayaranController pembayaranController = new PembayaranController();

    public String getLastError() { 
        return lastError; 
    }

    public String generateKodeTransaksi() {
        String datePart = new SimpleDateFormat("yyyyMMdd").format(new Date());
        String prefix = "TRX-" + datePart + "-";
        String sql = "SELECT COUNT(*) + 1 AS next_num FROM transaksi WHERE kode_transaksi LIKE ?";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, prefix + "%");
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) return String.format("%s%03d", prefix, rs.getInt("next_num"));
                }
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
        }
        return prefix + "001";
    }

    public boolean prosesTransaksi(Transaksi trx, List<DetailTransaksi> details, Pembayaran pembayaran) {
        if (details == null || details.isEmpty()) {
            lastError = "Keranjang belanja tidak boleh kosong.";
            return false;
        }
        Connection conn = null;
        try {
            conn = Koneksi.getConnection();
            conn.setAutoCommit(false);

            String sqlTrx = "INSERT INTO transaksi (kode_transaksi, id_user, subtotal, diskon_persen, diskon_nominal, total_bayar) VALUES (?, ?, ?, ?, ?, ?)";
            int generatedId;
            try (PreparedStatement ps = conn.prepareStatement(sqlTrx, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, trx.getKodeTransaksi());
                ps.setInt(2, trx.getIdUser());
                ps.setDouble(3, trx.getSubtotal());
                ps.setDouble(4, trx.getDiskonPersen());
                ps.setDouble(5, trx.getDiskonNominal());
                ps.setDouble(6, trx.getTotalBayar());
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (!keys.next()) throw new SQLException("Gagal mendapatkan ID transaksi.");
                    generatedId = keys.getInt(1);
                }
            }

            trx.setIdTransaksi(generatedId);
            trx.setTanggalTransaksi(new Timestamp(System.currentTimeMillis()));

            for (DetailTransaksi dt : details) {
                dt.setIdTransaksi(generatedId);
                if (!barangController.kurangiStok(conn, dt.getIdBarang(), dt.getJumlah())) {
                    throw new SQLException("Stok tidak mencukupi untuk barang: " + dt.getNamaBarang());
                }
                detailController.insert(conn, dt);
            }

            pembayaran.setIdTransaksi(generatedId);
            pembayaranController.insert(conn, pembayaran);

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

    public List<Transaksi> getAll() { 
        return cariTransaksi(""); 
    }

    public List<Transaksi> cariTransaksi(String keyword) {
        List<Transaksi> list = new ArrayList<>();
        String sql = "SELECT t.id_transaksi, t.kode_transaksi, t.id_user, u.nama_lengkap, "
                   + "t.tanggal_transaksi, t.subtotal, t.diskon_persen, t.diskon_nominal, t.total_bayar, "
                   + "COALESCE(p.metode_pembayaran, '-') AS metode_pembayaran "
                   + "FROM transaksi t JOIN `user` u ON t.id_user = u.id_user "
                   + "LEFT JOIN pembayaran p ON t.id_transaksi = p.id_transaksi "
                   + "WHERE t.kode_transaksi LIKE ? OR u.nama_lengkap LIKE ? "
                   + "ORDER BY t.tanggal_transaksi DESC";
        String pattern = "%" + keyword.trim() + "%";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, pattern);
                ps.setString(2, pattern);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Transaksi t = new Transaksi(
                            rs.getInt("id_transaksi"), rs.getString("kode_transaksi"), rs.getInt("id_user"),
                            rs.getTimestamp("tanggal_transaksi"), rs.getDouble("subtotal"),
                            rs.getDouble("diskon_persen"), rs.getDouble("diskon_nominal"), rs.getDouble("total_bayar")
                        );
                        t.setNamaKasir(rs.getString("nama_lengkap"));
                        t.setMetodePembayaran(rs.getString("metode_pembayaran"));
                        list.add(t);
                    }
                }
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
        }
        return list;
    }

    public Transaksi getByKode(String kodeTransaksi) {
        String sql = "SELECT t.id_transaksi, t.kode_transaksi, t.id_user, u.nama_lengkap, "
                   + "t.tanggal_transaksi, t.subtotal, t.diskon_persen, t.diskon_nominal, t.total_bayar, "
                   + "COALESCE(p.metode_pembayaran, '-') AS metode_pembayaran "
                   + "FROM transaksi t JOIN `user` u ON t.id_user = u.id_user "
                   + "LEFT JOIN pembayaran p ON t.id_transaksi = p.id_transaksi "
                   + "WHERE t.kode_transaksi = ?";
        try {
            Connection conn = Koneksi.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, kodeTransaksi.trim());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        Transaksi t = new Transaksi(
                            rs.getInt("id_transaksi"), rs.getString("kode_transaksi"), rs.getInt("id_user"),
                            rs.getTimestamp("tanggal_transaksi"), rs.getDouble("subtotal"),
                            rs.getDouble("diskon_persen"), rs.getDouble("diskon_nominal"), rs.getDouble("total_bayar")
                        );
                        t.setNamaKasir(rs.getString("nama_lengkap"));
                        t.setMetodePembayaran(rs.getString("metode_pembayaran"));
                        return t;
                    }
                }
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
        }
        return null;
    }
}
