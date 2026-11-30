package model;

public class DetailTransaksi {
    private int idDetail;
    private int idTransaksi;
    private int idBarang;
    private int jumlah;
    private double hargaSatuan;
    private double subTotal;
    private String kodeBarang;
    private String namaBarang;
    
    public DetailTransaksi() {
        
    }
    
    public DetailTransaksi(int idDetail,
                            int idTransaksi,
                            int idBarang,
                            int jumlah, 
                            double hargaSatuan,
                            double subTotal){
        this.idDetail = idDetail;
        this.idTransaksi = idTransaksi;
        this.idBarang = idBarang;
        this.jumlah = jumlah;
        this.hargaSatuan = hargaSatuan;
        this.subTotal =subTotal;
    }

    public int getIdDetail() {
        return idDetail;
    }

    public int getIdTransaksi() {
        return idTransaksi;
    }

    public int getIdBarang() {
        return idBarang;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public String getKodeBarang() {
        return kodeBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setIdDetail(int idDetail) {
        this.idDetail = idDetail;
    }

    public void setIdTransaksi(int idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public void setIdBarang(int idBarang) {
        this.idBarang = idBarang;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public void setHargaSatuan(double hargaSatuan) {
        this.hargaSatuan = hargaSatuan;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    public void setKodeBarang(String kodeBarang) {
        this.kodeBarang = kodeBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }
}
