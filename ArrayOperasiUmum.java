public class ArrayOperasiUmum {
    public static void main(String[] args) {
      int[] data = {40, 70, 55, 90, 30};

        // Hitung total & rata-rata
        int total = 0;
        for (int d : data) { total += d; }
        double rata = (double) total / data.length;
        System.out.printf("Total: %d, Rata-rata: %.1f%n", total, rata);
        // Output: Total: 285, Rata-rata: 57.0

        // Cari nilai terbesar & terkecil
        int maks = data[0];
        int min  = data[0];
        for (int d : data)      {
            if (d > maks) maks = d;
            if (d < min)  min  = d;
        }
        System.out.println("Maks: " + maks + ", Min: " + min); // Maks: 90, Min: 30
        
    }
}
