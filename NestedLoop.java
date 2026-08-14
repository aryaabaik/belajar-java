public class NestedLoop {
    public static void main(String[] args) {
       // Cetak tabel perkalian 5x5
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println(); // baris baru setelah tiap baris
        }
        // Output:
        //    1    2    3    4    5
        //    2    4    6    8   10
        //    3    6    9   12   15
        //    4    8   12   16   20
        //    5   10   15   20   25

    }
}
