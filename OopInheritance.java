public class OopInheritance {
    public static class Hewan {
        
        protected String nama; //protected = bisa di akses subclass
        protected int umur;
        
        public Hewan(String nama, int umur) {
            this.nama = nama;
            this.umur = umur;
        }
        
        public void bersuara(){
            System.out.println(nama + " bersuara miaw");
        }

        public void makan(){
            System.out.println(nama + " sedang makan ikan");
        }

        @Override
        public String toString(){
            return nama + " (umur " + umur + ")";
        }
    } 

    //Class ANAK (child/subclass) - extends = mewarisi dari Hewan 
    public class Kucing extends Hewan {
        private String warnaRambut;

        public Kucing(String nama, int umur, String warnaRambut) {
            super(nama, umur); // <- wajib panggil construct induk 
            this.warnaRambut = warnaRambut;
        }

        // @Override ubah perilaku method induk 
        @Override
        public void bersuara() {
            System.out.println(nama + ": Meong!");
        }

        //method tambahan yang hanya ada di kucing 
        public void mendengkur() {
            System.out.println(nama + " (" + warnaRambut + "): purrr...");
        }
    }

    public class Ayam extends Hewan {
        public Ayam (String nama, int umur) {
            super(nama, umur);
        }

        @Override
        public void bersuara() {
            System.out.println(nama + ": kukuruyuk!");
        }
    }

    //penggunaan 
        public static void main(String[] args) {
        OopInheritance oop = new OopInheritance();
        Kucing k = oop.new Kucing("Tom", 3, "Abu-abu");
        k.bersuara();
        k.makan();
        k.mendengkur();

        System.out.println(k instanceof Hewan);  // true (Kucing adalah Hewan)
        System.out.println(k instanceof Kucing); 
    }
}
