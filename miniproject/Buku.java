package miniproject;

public class Buku {
    private String judul;
    private String pengarang;
    private int tahun;
    private int stok;
    private double harga;

    public Buku(String judul, String pengarang, int tahun, int stok, double harga) {
        this.judul = judul;
        this.pengarang = pengarang;
        this.tahun = tahun;
        this.stok = stok;
        this.harga = harga;
    }

    public String getJudul() {
        return judul;
    }

    public String getPengarang() {
        return pengarang;
    }

    public int getTahun() {
        return tahun;
    }

    public int getStok() {
        return stok;
    }

    public double getHarga() {
        return harga;
    }

    public void kurangiStok() {
        stok--;
    }

    public void tambahStok() {
        stok++;
    }

    @Override
    public String toString() {
        return judul + " | " + pengarang
                + " | " + tahun
                + " | " + stok
                + " | Rp." + harga;
    }
}