package latihan2;

import java.util.Scanner;

public class TebakAngka {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int rahasia = (int)(Math.random() * 100) + 1; // 1-100
        int tebakan;
        int percobaan = 0;

        System.out.println("Tebak angka antara 1-100!");

        do {
            System.out.print("Masukkan tebakan: ");
            tebakan = input.nextInt();
            percobaan++;

            if (tebakan < rahasia) {
                System.out.println("Terlalu kecil!");
            } else if (tebakan > rahasia) {
                System.out.println("Terlalu besar!");
            } else {
                System.out.println("Selamat! Tebakan benar dalam " + percobaan + " kali percobaan.");
            }

        } while (tebakan != rahasia);

        input.close();
    }
}