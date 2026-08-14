public class OOP {
    //definisi class - blueprint atau cetakan 
    public static class Mahasiswa {
        //Field (atribut/properti) - pakai private untuk enkapulalsi 
        private String nama;
        private int nim;
        private double ipk;
        public Mahasiswa() {}

        //construct - dipanggil saat membuat objek baru 
        public Mahasiswa(String nama, int nim) {
            this.nama = nama;
            this.nim = nim;
            this.ipk = 0.0;
        }

        //construct overloading - boleh ada lebih dari satu 
        // public Mahasiswa(String nama, int nim, double ipk) {
        //     this.nama = nama;
        //     this.nim = nim;
        //     this.ipk = ipk;
        // }

        

        //Getter - Ambil nilai field 
        public String getNama() {return nama;}
        public int getNim() {return nim;}
        public double getIpk() {return ipk;}

        //Setter - ubah nilai field (dengan validasi)
        public void setNama(String nama) {
            if (nama != null && !nama.isEmpty()) this.nama = nama;
        }
        public void setIpk(double ipk) {
            if (ipk >= 0.0 && ipk <= 4.0) this.ipk = ipk;
        }

        //method biasa 
        public void perkenalan() {
            System.out.printf("Halo! Saya %s, NIM %d, IPK saya %.2f%n", nama, nim, ipk);
        }

        //overide toString() untuk representasi teks objek 
        @Override
        public String toString() {
            return String.format("Mahasiswa{nama='%s', nim='%d', ipk=%.2fn}", nama, nim, ipk );
        }
    }
    //membuat objek (instance) dari class
    public static void main(String[] args) {
        Mahasiswa m1 = new Mahasiswa("Budi Santoso", 1234542);
        Mahasiswa m2 = new Mahasiswa("Arya Adhitya", 2001342);

        m1.setIpk(2.75);
        m1.perkenalan();

        System.out.println(m1);
        System.out.println(m2);
    }

}

