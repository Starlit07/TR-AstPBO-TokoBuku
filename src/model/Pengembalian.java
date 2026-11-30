package model;

import java.sql.Timestamp;

public class Pengembalian {
    private int idPengembalian;
    private int idTransaksi;
    private String kodeTransaksi;
    private int idUser;
    private String namaKasir;
    private Timestamp tanggalPengembalian;
    private String alasan;
    private double totalPengembalian;
    
    public Pengembalian() {
        
    }
    
    public Pengembalian(int idPengembalian, 
                        int idTransaksi, 
                        int idUser, 
                        Timestamp tanggalPengembalian,
                        String alasan, 
                        double totalPengembalian) {
        this.idPengembalian = idPengembalian;
        this.idTransaksi = idTransaksi;
        this.idUser = idUser;
        this.tanggalPengembalian = tanggalPengembalian;
        this.alasan = alasan;
        this.totalPengembalian = totalPengembalian;
    }

    public int getIdPengembalian() {
        return idPengembalian;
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

    public Timestamp getTanggalPengembalian() {
        return tanggalPengembalian;
    }

    public String getAlasan() {
        return alasan;
    }

    public double getTotalPengembalian() {
        return totalPengembalian;
    }

    public void setIdPengembalian(int idPengembalian) {
        this.idPengembalian = idPengembalian;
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

    public void setTanggalPengembalian(Timestamp tanggalPengembalian) {
        this.tanggalPengembalian = tanggalPengembalian;
    }

    public void setAlasan(String alasan) {
        this.alasan = alasan;
    }

    public void setTotalPengembalian(double totalPengembalian) {
        this.totalPengembalian = totalPengembalian;
    }
}
