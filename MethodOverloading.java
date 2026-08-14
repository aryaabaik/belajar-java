public class MethodOverloading {
    public static int luas(int sisi) {
        return sisi * sisi;  // persegi
    }

    public static int luas(int panjang, int lebar) {
        return panjang * lebar;  // persegi panjang
    }

    public static double luas(double radius) {
        return Math.PI * radius * radius;  // lingkaran
    } 
    public static void main(String[] args) {
        // Nama sama, parameter berbeda — Java akan pilih yang sesuai
        System.out.println(luas(5));    // 25 (persegi)
        System.out.println(luas(4, 6)); // 24 (persegi panjang)
        System.out.println(luas(3.0));  // 28.27... (lingkaran)
    }
}
