import java.util.Scanner;

public class WhileLoop {
    public static void main(String[] args) {
       // Format: while (kondisi) { ... }

        Scanner scanner = new Scanner(System.in);
        int angka = 0;
        while (angka <= 0) {
            System.out.print("Masukkan angka positif: ");
            angka = scanner.nextInt();
            if (angka <= 0) System.out.println("Angka harus positif!");
        }
        System.out.println("Angka diterima: " + angka);
        scanner.close();

    }
}
