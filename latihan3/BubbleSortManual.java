package latihan3;

public class BubbleSortManual {
    public static void main(String[] args) {

        int[] data = {5, 2, 9, 1, 5, 6};

        // Mengurutkan data
        for (int i = 0; i < data.length; i++) {

            for (int j = 0; j < data.length - 1; j++) {

                if (data[j] > data[j + 1]) {

                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }

        // Menampilkan hasil
        for (int angka : data) {
            System.out.print(angka + " ");
        }
    }
}