package model;

import java.sql.Timestamp;

public class Transaksi {
    private int idTransaksi;
    private String kodeTransaksi;
    private int idUser;
    private String namaKasir;
    private Timestamp tanggalTransaksi;
    private double subtotal;
    private double diskonPersen;
    private double diskonNominal;
    private double totalBayar;
    private String metodePembayaran;
    
    public Transaksi() {
        
    }
    
    public Transaksi(int idTransaksi, 
                    String kodeTransaksi, 
                    int idUser, 
                    Timestamp tanggalTransaksi,
                    double subtotal, 
                    double diskonPersen, 
                    double diskonNominal, 
                    double totalBayar) {
        this.idTransaksi = idTransaksi;
        this.kodeTransaksi = kodeTransaksi;
        this.idUser = idUser;
        this.tanggalTransaksi = tanggalTransaksi;
        this.subtotal = subtotal;
        this.diskonPersen = diskonPersen;
        this.diskonNominal = diskonNominal;
        this.totalBayar = totalBayar;
    }

    public int getIdTransaksi() {
        return idTransaksi;
    }

    public String getKodeTransaksi() {
        return kodeTransaksi;
    }

    public int getIdUser() {
        return idUser;
    }

    public String getNamaKasir() {
        return namaKasir;
    }

    public Timestamp getTanggalTransaksi() {
        return tanggalTransaksi;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiskonPersen() {
        return diskonPersen;
    }

    public double getDiskonNominal() {
        return diskonNominal;
    }

    public double getTotalBayar() {
        return totalBayar;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public void setIdTransaksi(int idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public void setKodeTransaksi(String kodeTransaksi) {
        this.kodeTransaksi = kodeTransaksi;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public void setNamaKasir(String namaKasir) {
        this.namaKasir = namaKasir;
    }

    public void setTanggalTransaksi(Timestamp tanggalTransaksi) {
        this.tanggalTransaksi = tanggalTransaksi;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public void setDiskonPersen(double diskonPersen) {
        this.diskonPersen = diskonPersen;
    }

    public void setDiskonNominal(double diskonNominal) {
        this.diskonNominal = diskonNominal;
    }

    public void setTotalBayar(double totalBayar) {
        this.totalBayar = totalBayar;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }
}
