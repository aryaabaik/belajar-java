package latihan2;

import java.util.Scanner;

public class CekPalindrom {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan string: ");
        String teks = input.nextLine();

        // Hapus spasi dan ubah ke huruf kecil biar lebih akurat
        String bersih = teks.replaceAll("\\s+", "").toLowerCase();

        String reverse = new StringBuilder(bersih).reverse().toString();

        if (bersih.equals(reverse)) {
            System.out.println("\"" + teks + "\" adalah palindrom.");
        } else {
            System.out.println("\"" + teks + "\" bukan palindrom.");
        }

        input.close();
    }
}