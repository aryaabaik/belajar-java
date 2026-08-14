package miniproject;

import java.util.ArrayList;

public class Anggota {
    private int id;
    private String nama;
    private ArrayList<Buku> daftarPinjaman;

    public Anggota(int id, String nama) {
        this.id = id;
        this.nama = nama;
        this.daftarPinjaman = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public ArrayList<Buku> getDaftarPinjaman() {
        return daftarPinjaman;
    }

    public void pinjamBuku(Buku buku) {
        daftarPinjaman.add(buku);
    }

    public void kembalikanBuku(Buku buku) {
        daftarPinjaman.remove(buku);
    }

    @Override
    public String toString() {
        return id + " | " + nama;
    }
}