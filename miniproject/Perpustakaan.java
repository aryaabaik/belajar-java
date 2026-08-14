package miniproject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.stream.Collectors;

public class Perpustakaan {

    private HashMap<String, Buku> daftarBuku;
    private HashMap<String, Anggota> daftarAnggota;

    public Perpustakaan() {
        daftarBuku = new HashMap<>();
        daftarAnggota = new HashMap<>();
    }

    
    public void tambahBuku(Buku buku) {
        daftarBuku.put(
            buku.getJudul(),
            buku
        );
    }

    
    public void hapusBuku(String judul) {
        daftarBuku.remove(judul);
    }

    
    public void tambahAnggota(Anggota anggota) {
        daftarAnggota.put(
            String.valueOf(anggota.getId()),
            anggota
        );
    }

   
    public ArrayList<Buku> cariBuku(String keyword) {

        return daftarBuku.values()
                .stream()
                .filter(b ->
                    b.getJudul().toLowerCase()
                        .contains(keyword.toLowerCase())
                    ||
                    b.getPengarang().toLowerCase()
                        .contains(keyword.toLowerCase())
                )
                .collect(
                    Collectors.toCollection(ArrayList::new)
                );
    }

 
    public ArrayList<Buku> urutkanHarga() {

        ArrayList<Buku> hasil =
                new ArrayList<>(daftarBuku.values());

        Collections.sort(
            hasil,
            Comparator.comparingDouble(
                Buku::getHarga
            )
        );

        return hasil;
    }

  
    public void pinjamBuku(
        String idAnggota,
        String judulBuku
    ) throws PinjamanException {

        Anggota anggota =
            daftarAnggota.get(idAnggota);

        if (anggota == null) {
            throw new PinjamanException(
                "Anggota tidak ditemukan!"
            );
        }

        Buku buku =
            daftarBuku.get(judulBuku);

        if (buku == null) {
            throw new PinjamanException(
                "Buku tidak ditemukan!"
            );
        }

        if (buku.getStok() <= 0) {
            throw new PinjamanException(
                "Stok buku habis!"
            );
        }

        buku.kurangiStok();

        anggota.pinjamBuku(buku);

        System.out.println(
            anggota.getNama()
            + " berhasil meminjam "
            + buku.getJudul()
        );
    }

   
    public void kembalikanBuku(
        String idAnggota,
        String judulBuku
    ) throws PinjamanException {

        Anggota anggota =
            daftarAnggota.get(idAnggota);

        if (anggota == null) {
            throw new PinjamanException(
                "Anggota tidak ditemukan!"
            );
        }

        Buku buku =
            daftarBuku.get(judulBuku);

        if (buku == null) {
            throw new PinjamanException(
                "Buku tidak ditemukan!"
            );
        }

        if (!anggota.getDaftarPinjaman().contains(buku)) {
            throw new PinjamanException(
                "Buku tersebut tidak sedang dipinjam!"
            );
        }

        // Tambah stok
        buku.tambahStok();

        anggota.kembalikanBuku(buku);

        System.out.println(
            anggota.getNama()
            + " mengembalikan "
            + buku.getJudul()
        );
    }

    
    public void tampilkanBuku() {

        for (Buku b : daftarBuku.values()) {
            System.out.println(b);
        }
    }

    
    public void tampilkanPinjaman(String idAnggota)
        throws PinjamanException {

        Anggota anggota =
            daftarAnggota.get(idAnggota);

        if (anggota == null) {
            throw new PinjamanException(
                "Anggota tidak ditemukan!"
            );
        }

        System.out.println(
            "Buku yang dipinjam "
            + anggota.getNama()
            + ":"
        );

        for (Buku buku : anggota.getDaftarPinjaman()) {
            System.out.println("- " + buku.getJudul());
        }
    }

    

    public class PinjamanException extends Exception {

        public PinjamanException(String message) {
            super(message);
        }
    }
}