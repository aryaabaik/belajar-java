        package miniproject;

        import java.util.ArrayList;

        public class Peminjaman {

            public static void main(String[] args) {

                Perpustakaan perpustakaan =
                    new Perpustakaan();

                
                perpustakaan.tambahBuku(
                    new Buku(
                        "Laskar Pelangi",
                        "Andrea Hirata",
                        2005,
                        20,
                        50.0
                    )
                );

                perpustakaan.tambahBuku(
                    new Buku(
                        "Dilan 1997",
                        "Pidi Baiq",
                        2025,
                        30,
                        60.0
                    )
                );

                perpustakaan.tambahBuku(
                    new Buku(
                        "Senandika",
                        "Arya Adhitya",
                        2025,
                        15,
                        25.0
                    )
                );

                perpustakaan.tambahBuku(
                    new Buku(
                        "Naruto Shippuden",
                        "Masashi Kishimoto",
                        2005,
                        70,
                        100.0
                    )
                );

                
                perpustakaan.tambahAnggota(
                    new Anggota(1223, "Alham")
                );

                perpustakaan.tambahAnggota(
                    new Anggota(1234, "Gumilang")
                );

                
                System.out.println(
                    "======= DAFTAR BUKU ======="
                );

                perpustakaan.tampilkanBuku();

                
                System.out.println(
                    "\n======= CARI DILAN ======="
                );

                ArrayList<Buku> hasil =
                    perpustakaan.cariBuku("Dilan");

                for (Buku b : hasil) {
                    System.out.println(b);
                }

                
                System.out.println(
                    "\n======= URUTKAN HARGA ======="
                );

                ArrayList<Buku> urut =
                    perpustakaan.urutkanHarga();

                for (Buku b : urut) {
                    System.out.println(b);
                }

                
                try {

                    System.out.println(
                        "\n======= PEMINJAMAN ======="
                    );

                    perpustakaan.pinjamBuku(
                        "1223",
                        "Dilan 1997"
                    );

                    
                    perpustakaan.tampilkanPinjaman(
                        "1223"
                    );

                    
                    System.out.println(
                        "\n======= PENGEMBALIAN ======="
                    );

                    perpustakaan.kembalikanBuku(
                        "1223",
                        "Dilan 1997"
                    );

                } catch (
                    Perpustakaan.PinjamanException e
                ) {

                    System.out.println(
                        "ERROR: " + e.getMessage()
                    );
                }
            }
        }