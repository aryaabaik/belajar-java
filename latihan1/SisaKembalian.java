package latihan1;

import java.util.Scanner;

public class SisaKembalian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan harga barang: ");
        double hargaBarang = input.nextDouble();

        System.out.print("Masukkan uang yang dibayarkan: ");
        double uangDibayar = input.nextDouble();

        double kembalian = uangDibayar - hargaBarang;

        if (kembalian < 0) {
            System.out.println("Uang tidak cukup!");
        } else {
            System.out.println("Kembalian: " + kembalian);
        }

        input.close();
    }
}