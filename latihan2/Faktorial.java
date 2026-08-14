package latihan2;

import java.util.Scanner;

public class Faktorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();

        long hasil = 1;
        for (int i = 1; i <= angka; i++) {
            hasil *= i;
        }

        System.out.println("Faktorial dari " + angka + " adalah " + hasil);

        input.close();
    }
}