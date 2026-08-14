import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nama Anda: ");
        String nama = scanner.nextLine(); // baca satu baris penuh

        System.out.print("Masukkan umur: ");
        int umur = scanner.nextInt();     // baca integer

        System.out.print("Masukkan IPK: ");
        double ipk = scanner.nextDouble(); // baca double

        System.out.printf("Halo %s! Umur %d,  IPK Anda : %.2f%n", nama, umur, ipk);
        scanner.close(); // tutup scanner setelah selesai
    }
}
