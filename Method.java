public class Method {
    // Format:
// [modifier] [tipe_return] namaMethod([parameter]) {
//     // body
//     return nilai; // jika tipe_return bukan void
// }

// Method void — tidak mengembalikan nilai
public static void tampilkanSalam(String nama) {
    System.out.println("Halo, " + nama + "!");
}

// Method dengan return value
public static int tambah(int a, int b) {
    return a + b;
}

public static double hitungRata(int[] nilai) {
    int total = 0;
    for (int n : nilai) total += n;
    return (double) total / nilai.length;
}

// Cara memanggil
public static void main(String[] args) {
    tampilkanSalam("Budi");          // Output: Halo, Budi!
    int hasil = tambah(5, 3);        // hasil = 8
    System.out.println(hasil);       // 8

    int[] n = {80, 90, 70};
    System.out.printf("Rata: %.1f%n", hitungRata(n)); // Rata: 80.0
}



}
