package latihan1;

import java.util.Scanner;

public class HitungDiskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan total belanja: ");
        double totalBelanja = input.nextDouble();

        double diskon = 0;
        if (totalBelanja >= 500000) {
            diskon = 0.10;
        }
        double jumlahDiskon = totalBelanja * diskon;
        double totalSetelahDiskon = totalBelanja - jumlahDiskon;

        System.out.println("Diskon: " + diskon);
        System.out.println("Total setelah diskon: " + totalSetelahDiskon);

        input.close();
    }
}