public class OopEnkapulasi {
    public class RekeningBank {
    private double saldo; // private — tidak bisa diakses langsung dari luar

    public RekeningBank(double saldoAwal) {
        if (saldoAwal < 0) throw new IllegalArgumentException("Saldo awal tidak boleh negatif!");
        this.saldo = saldoAwal;
    }

    public double getSaldo() { return saldo; } // boleh lihat

    // Tidak ada setSaldo() langsung — harus lewat deposit/withdraw
    public void deposit(double jumlah) {
        if (jumlah <= 0) throw new IllegalArgumentException("Jumlah deposit harus positif!");
        saldo += jumlah;
    }

    public void withdraw(double jumlah) {
        if (jumlah <= 0) throw new IllegalArgumentException("Jumlah harus positif!");
        if (jumlah > saldo) throw new IllegalStateException("Saldo tidak cukup!");
        saldo -= jumlah;
    }
}
   public static void main(String[] args) {
        OopEnkapulasi outer = new OopEnkapulasi();
        RekeningBank rekening = outer.new RekeningBank(1000);
        System.out.println("Saldo awal: " + rekening.getSaldo());
        rekening.deposit(500);
        System.out.println("Saldo setelah deposit: " + rekening.getSaldo());
        rekening.withdraw(300);
        System.out.println("Saldo setelah withdraw: " + rekening.getSaldo());
    }


}
