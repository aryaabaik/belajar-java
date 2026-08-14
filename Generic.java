import java.util.ArrayList;

public class Generic {
    
    static class Kotak<T> {
        private T isi;

        public Kotak(T isi) {
            this.isi = isi;
        }

        public T getIsi() {
            return isi;
        }
    }
    public static <T> void cetak(T[] arr) {

    for (T item : arr) {
        System.out.print(item + " ");
    }

    System.out.println();
    }

    public static <T> void cetakGen(T data){
        System.out.println(data);
    }

    public static void main(String[] args) {

        ArrayList<String> nama = new ArrayList<>();

        nama.add("Arya");
        nama.add("Budi");
        nama.add("Citra");

        System.out.println(nama);

        System.out.println("================================"); 
        System.out.println("Generic Class");
        
        Kotak<String> kotakNama = new Kotak<>("Arya");
        Kotak<Integer> kotakUmur = new Kotak<>(100);
        
        System.out.println("Nama: " + kotakNama.getIsi());
        System.out.println("Umur: " + kotakUmur.getIsi());

        System.out.println("================================"); 
        System.out.println("Generic Method");

        Integer[] angka = {1, 2, 3, 4, 5};
        String[] name = {"Arya", "Budi", "Citra"};

        cetak(angka);
        cetak(name);

        System.out.println("--------------------------------");
        cetakGen("Haii!");
        cetakGen(100);
        cetakGen(3.14);
        cetakGen(true);

    }
}