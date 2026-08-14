public class ForLoop {
    public static void main(String[] args) {
    // Format: for (inisialisasi; kondisi; update) { ... }

    // Cetak angka 1-5
    for (int i = 1; i <= 5; i++) {
        System.out.println("Angka ke-" + i);
    }

    // Hitung total 1+2+...+100
    int total = 0;
    for (int i = 1; i <= 50; i++) {
        total += i;
    }
    System.out.println("Total: " + total); // Total: 5050

    // Loop dari belakang
    for (int i = 10; i >= 1; i--) {
        System.out.print(i + " ");
    }
    // Output: 10 9 8 7 6 5 4 3 2 1

    }
}
