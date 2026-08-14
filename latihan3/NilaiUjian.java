package latihan3;

public class NilaiUjian {
    public static void main(String[] args) {
      int[] nilai = {40, 45, 50, 55, 60, 70, 75, 80, 85, 90};
      
      // Cari nilai terbesar & terkecil
      int maks = nilai[0];
      int min  = nilai[0];
      for (int d : nilai  )      {
          if (d > maks) maks = d;
          if (d < min)  min  = d;
      }
        System.out.println("Nilai Tertinggi: " + maks + ", Nilai Terendah: " + min); // Maks: 90, Min: 40
        // Hitung total & rata-rata
        int total = 0;
        for (int d : nilai) { total += d; }
        double rata = (double) total / nilai.length;
        System.out.printf("Total: %d, Rata-rata: %.1f%n", total, rata);
        // Output: Total: 650, Rata-rata: 65.0

        int jumlahLulus = 0;
        for (int d : nilai) {
            if (d >= 70) jumlahLulus++;
        }
        System.out.println("Jumlah Mahasiswa Lulus: " + jumlahLulus);

    }
}