public class Array {
    public static void main(String[] args) {
        // Cara 1: Deklarasi ukuran, isi nanti
    int[] nilai = new int[5]; // Array 5 slot (index 0-4), semua awalnya 0
    nilai[0] = 85;
    nilai[1] = 72;
    nilai[2] = 90;

    // Cara 2: Deklarasi langsung dengan nilai (paling umum)
    int[] nilai2 = {85, 72, 90, 68, 95};
    System.out.println("nilai2[2] = " + nilai2[2]); // mengakses nilai2 agar variabel digunakan

    // Array String 
    String[] nama = {"Budi", "Siti", "Andi", "Dewi"};

    // Akses elemen
    System.out.println(nama[0]);               // Budi (index 0 = elemen pertama)
    System.out.println(nama[nama.length - 1]); // Dewi (elemen terakhir)
    System.out.println(nama.length);           // 4 (jumlah elemen)

    }
}

