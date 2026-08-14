public enum EnumDenganFieldMethod {
    MENUNGGU("Menunggu Pembayaran", false),
    DIBAYAR("Sudah Dibayar", true),
    DIPROSES("Sedang Diproses", true),
    DIKIRIM("Dalam Pengiriman", true),
    SELESAI("Pesanan Selesai", true),
    DIBATALKAN("Pesanan Dibatalkan", false);

    private final String deskripsi;
    private final boolean aktif;

    // Constructor enum (selalu private)
    EnumDenganFieldMethod(String deskripsi, boolean aktif) {
        this.deskripsi = deskripsi;
        this.aktif     = aktif;
    }

    public String getDeskripsi() { return deskripsi; }
    public boolean isAktif()     { return aktif; }
    
    public static void main(String[] args) {
        System.out.println("Demo EnumDenganFieldMethod:");
        for (EnumDenganFieldMethod s : EnumDenganFieldMethod.values()) {
            System.out.printf("- %s: %s (aktif=%b)%n", s.name(), s.getDeskripsi(), s.isAktif());
        }

        // Contoh penggunaan
        EnumDenganFieldMethod status = EnumDenganFieldMethod.DIBAYAR;
        System.out.println("Contoh: status = " + status + " -> " + status.getDeskripsi());
    }
}