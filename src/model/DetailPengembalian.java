package model;

public class DetailPengembalian {
    private int idDetailPengembalian;
    private int idPengembalian;
    private int idDetail;
    private int jumlah;
    private double subTotal;
    private int idBarang;
    private String namaBarang;
    
    public DetailPengembalian() {
        
    }
    
    public DetailPengembalian(int idDetailPengembalian,
                                int idPengembalian,
                                int idDetail,
                                int jumlah,    
                                double subTotal){
        this.idDetailPengembalian = idDetailPengembalian;
        this.idPengembalian = idPengembalian;
        this.idDetail = idDetail;
        this.jumlah = jumlah;
        this.subTotal = subTotal;
    }

    public int getIdDetailPengembalian() {
        return idDetailPengembalian;
    }

    public int getIdPengembalian() {
        return idPengembalian;
    }

    public int getIdDetail() {
        return idDetail;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public int getIdBarang() {
        return idBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setIdDetailPengembalian(int idDetailPengembalian) {
        this.idDetailPengembalian = idDetailPengembalian;
    }

    public void setIdPengembalian(int idPengembalian) {
        this.idPengembalian = idPengembalian;
    }

    public void setIdDetail(int idDetail) {
        this.idDetail = idDetail;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    public void setIdBarang(int idBarang) {
        this.idBarang = idBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }
}
