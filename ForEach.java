import java.util.List;

public class ForEach {
    public static void main(String[] args) {
        int[] nilai = {85, 72, 90, 68, 95};

        // Cara lama — with index
        for (int i = 0; i < nilai.length; i++) {
            System.out.println(nilai[i]);
        }
        System.out.println("-------------------");
        // Cara modern — for-each (lebih bersih, tidak perlu index)
        for (int n : nilai) {
            System.out.println(n);
        }
        System.out.println("-------------------");

        // For-each dengan List
        List<String> nama = List.of("Budi", "Siti", "Andi");
        for (String n : nama) {
            System.out.println(n);
        }

    }
}
