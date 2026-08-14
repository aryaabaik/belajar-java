public class Output {
    public static void main(String[] args) {
    String nama = "Siti";
    int umur = 22;
    double ipk = 3.85;

    System.out.println("Cara 1: Concatenation dengan +");
    // Cara 1: Concatenation dengan +
    System.out.println("Nama: " + nama + ", Umur: " + umur);
    System.out.println();
    System.out.println("Cara 2: printf dengan format specifier (lebih rapi untuk angka)");
    // Cara 2: printf dengan format specifier (lebih rapi untuk angka)
    System.out.printf("Nama: %s, Umur: %d,  IPK Anda : %.2f%n", nama, umur, ipk);
    // Output: Nama: Siti, Umur: 22,  IPK Anda : 3.85
    System.out.println();
    System.out.println("Cara 3: String.format() — simpan ke variabel");
    // Cara 3: String.format() — simpan ke variabel
    String pesan = String.format("%-10s | %3d | %.1f", nama, umur, ipk);
    System.out.println(pesan); // Output: Siti       |  22 | 3.85
    }
}
