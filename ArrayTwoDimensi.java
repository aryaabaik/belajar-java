public class ArrayTwoDimensi {
    public static void main(String[] args) {
        // Deklarasi matriks 3x3
        int[][] matriks = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Akses elemen: matriks[baris][kolom]
        System.out.println(matriks[1][2]); // 6 (baris ke-1, kolom ke-2)

        System.out.println("================================");
        // Cetak semua elemen
        for (int i = 0; i < matriks.length; i++) {
            for (int j = 0; j < matriks[i].length; j++) {
                System.out.printf("%3d", matriks[i][j]);
            }
            System.out.println();
        }
        // Output:
        //  1  2  3
        //  4  5  6
        //  7  8  9

    }
}
