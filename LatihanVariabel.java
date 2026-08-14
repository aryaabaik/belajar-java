public class LatihanVariabel{
    public static void main(String[] args) {
        int umur = 20;
        double tinggi = 165.5;
        boolean sudahMakan = false;
        String namaKota = "Bandung";
        
        System.out.println("Umur: " + umur);
        System.out.println("Tinggi: " + tinggi);
        System.out.println("Sudah makan: " + sudahMakan);
        System.out.println("Kota: " + namaKota);
         
        System.out.println("---------------------------------");
        
        final double PAJAK = 0.11;
        System.out.println("Pajak: " + PAJAK);
        
        System.out.println("---------------------------------");

        double nilai = 7.5;
        int dibulatkan = (int) nilai; 

        String angkaText = "30";
        int angka = Integer.parseInt(angkaText);
        int hasilTambah = angka + dibulatkan; 
        System.out.println(hasilTambah); 


    }
}