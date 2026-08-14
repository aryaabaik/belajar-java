 import java.util.Collections;
import java.util.Comparator;

public class ArrayList {
    public static void main(String[] args) {

        java.util.ArrayList<String> nama = new java.util.ArrayList<>();

// Tambah elemen
nama.add("Budi");           // tambah di akhir
nama.add("Siti");
nama.add("Andi");
nama.add(1, "Dewi");        // sisipkan di index 1

// Akses & info
System.out.println(nama.get(0));          // Budi
System.out.println(nama.size());           // 4
System.out.println(nama.contains("Siti")); // true
System.out.println(nama.indexOf("Andi"));  // 3 (posisi pertama)
System.out.println(nama.isEmpty());        // false

// Ubah & hapus
nama.set(0, "Bambang");   // ganti index 0
nama.remove("Andi");       // hapus by nilai
nama.remove(0);            // hapus by index

// Loop
for (String n : nama) {
    System.out.println(n);
}
nama.forEach(n -> System.out.println(n));   // dengan lambda
nama.forEach(System.out::println);           // dengan method reference

// Sorting
Collections.sort(nama);                                    // A-Z
Collections.sort(nama, Collections.reverseOrder());        // Z-A
nama.sort(Comparator.comparing(String::length));           // by panjang

// Lainnya
Collections.shuffle(nama);       // acak urutan
Collections.reverse(nama);       // balik urutan
String maks = Collections.max(nama); // nilai terbesar
System.out.println(maks);

    }
}
