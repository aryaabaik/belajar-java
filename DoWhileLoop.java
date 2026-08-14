import java.util.Scanner;

public class DoWhileLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Format: do { ... } while (kondisi);
        // Berbeda dari while: kode dijalankan DULU, baru dicek kondisinya

        int pilihan;
        do {
            System.out.println("=== MENU ===");
            System.out.println("1. Hitung");
            System.out.println("2. Reset");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            pilihan = scanner.nextInt();
        } while (pilihan != 0);
        System.out.println("Program selesai.");
        scanner.close();
    }
}
