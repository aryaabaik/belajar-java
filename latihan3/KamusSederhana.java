package latihan3;

import java.util.Scanner;

public class KamusSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] inggris = {"apple", "banana", "cat", "dog", "jump"};
        String[] indonesia = {"apel", "pisang", "kucing", "anjing", "lompat"};

        System.out.print("Masukkan kata inggris: ");
        String kata = input.nextLine();

        boolean ditemukan = false;

        for (int i = 0; i < inggris.length; i++) {
            if (kata.equalsIgnoreCase(inggris[i])) {
                System.out.println("Artinya: " + indonesia[i]);
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Kata tidak ditemukan.");
        }

        input.close();
    }
}
