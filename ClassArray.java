import java.util.Arrays;

public class ClassArray {
    public static void main(String[] args) {

    int[] angka = {5, 2, 8, 1, 9, 3};

    // Sort ascending
    Arrays.sort(angka);
    System.out.println(Arrays.toString(angka)); // [1, 2, 3, 5, 8, 9]
    
    System.out.println("================================");
    // Binary search (array harus sudah di-sort!)
    int idx = Arrays.binarySearch(angka, 5);    // → 3 (posisi angka 5)
    System.out.println("Index angka 5: " + idx);
    
    System.out.println("================================");
    // Salin array
    int[] copy = Arrays.copyOf(angka, 4);        // 4 elemen pertama: [1, 2, 3, 5]
    int[] copy2 = Arrays.copyOfRange(angka, 2, 5); // index 2-4: [3, 5, 8]
    System.out.println("Copy: " + Arrays.toString(copy));
    System.out.println("Copy2: " + Arrays.toString(copy2));
    System.out.println("================================");
    
    // Isi dengan nilai yang sama
    int[] fill = new int[5];
    Arrays.fill(fill, 7); // [7, 7, 7, 7, 7]

    // Bandingkan dua array
    int[] a = {1, 2, 3};
    int[] b = {1, 2, 3};
    System.out.println(Arrays.equals(a, b)); // true

    }
}
