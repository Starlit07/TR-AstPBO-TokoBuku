package model;

import java.sql.Timestamp;

public class Pembayaran {
    private int idPembayaran;
    private int idTransaksi;
    private String metodePembayaran;
    private double jumlahBayar;
    private double kembalian;
    private Timestamp tanggalBayar;
    
    public Pembayaran() {
        
    }
    
    public Pembayaran(int idPembayaran,
                        int idTransaksi,
                        String metodePembayaran,
                        double jumlahBayar,
                        double kembalian){
        this.idPembayaran = idPembayaran;
        this.idTransaksi = idTransaksi;
        this.metodePembayaran = metodePembayaran;
        this.jumlahBayar = jumlahBayar;
        this.kembalian = kembalian;
    }

    public int getIdPembayaran() {
        return idPembayaran;
    }

    public int getIdTransaksi() {
        return idTransaksi;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public double getJumlahBayar() {
        return jumlahBayar;
    }

    public double getKembalian() {
        return kembalian;
    }

    public Timestamp getTanggalBayar() {
        return tanggalBayar;
    }

    public void setIdPembayaran(int idPembayaran) {
        this.idPembayaran = idPembayaran;
    }

    public void setIdTransaksi(int idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }

    public void setJumlahBayar(double jumlahBayar) {
        this.jumlahBayar = jumlahBayar;
    }

    public void setKembalian(double kembalian) {
        this.kembalian = kembalian;
    }

    public void setTanggalBayar(Timestamp tanggalBayar) {
        this.tanggalBayar = tanggalBayar;
    }
}
