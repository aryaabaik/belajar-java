public class OOPKeywoardSuper {
    public static void main(String[] args) {
        Mobil mobil = new Mobil("Toyota", 2022, 4);
        System.out.println(mobil.getInfo());
    }

    public static class Mobil extends Kendaraan {
        private int jumlahPintu;

        public Mobil(String merk, int tahun, int jumlahPintu) {
            super(merk, tahun);       // panggil constructor Kendaraan
            this.jumlahPintu = jumlahPintu;
        }

        @Override
        public String getInfo() {
            return super.getInfo() + ", " + jumlahPintu + " pintu";
            // super.getInfo() = panggil method induk
        }
    }
}

class Kendaraan {
    private String merk;
    private int tahun;

    public Kendaraan(String merk, int tahun) {
        this.merk = merk;
        this.tahun = tahun;
    }

    public String getInfo() {
        return merk + " (" + tahun + ")";
    }
}
