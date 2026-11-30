package model;

public class Barang {
    private int idBarang;
    private String kodeBarang;
    private String namaBarang;
    private int idKategori;
    private double harga;
    private int stok;
    private String namaKategori;
    
    public Barang() {
        
    }
    
    public Barang(int idBarang,
                String kodeBarang,
                String namaBarang,
                int idKategori,
                double harga,
                int stok){
        this.idBarang = idBarang;
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.idKategori = idKategori;
        this.harga = harga;
        this.stok = stok;
    }
    
    public Barang(int idBarang, String kodeBarang, String namaBarang, int idKategori, String namaKategori, double harga, int stok) {
        this(idBarang, kodeBarang, namaBarang, idKategori, harga, stok);
        this.namaKategori = namaKategori;
    }

    public int getIdBarang() {
        return idBarang;
    }

    public String getKodeBarang() {
        return kodeBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public int getIdKategori() {
        return idKategori;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }
    
    public String getNamaKategori() { 
        return namaKategori; 
    }

    public void setIdBarang(int idBarang) {
        this.idBarang = idBarang;
    }

    public void setKodeBarang(String kodeBarang) {
        this.kodeBarang = kodeBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public void setIdKategori(int idKategori) {
        this.idKategori = idKategori;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }
    
    public void setNamaKategori(String namaKategori) { 
        this.namaKategori = namaKategori; 
    }
}
