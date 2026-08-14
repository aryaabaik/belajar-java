public class Enum {
    public enum Hari {
    SENIN, SELASA, RABU, KAMIS, JUMAT, SABTU, MINGGU
}

public enum Arah {
    UTARA, SELATAN, TIMUR, BARAT
}

    // Penggunaan dalam metode utama
    public static void main(String[] args) {
        Hari hari = Hari.RABU;
        System.out.println(hari);           // RABU
        System.out.println(hari.name());    // RABU (nama konstanta sebagai String)
        System.out.println(hari.ordinal()); // 2 (indeks mulai dari 0)

        // Enum dalam switch
        switch (hari) {
            case SENIN, SELASA, RABU, KAMIS, JUMAT:
                System.out.println("Hari kerja");
                break;
            case SABTU, MINGGU:
                System.out.println("Akhir pekan!");
        }

        // Switch expression (lebih modern)
        String tipe = switch (hari) {
            case SENIN, SELASA, RABU, KAMIS, JUMAT -> "Hari kerja";
            case SABTU, MINGGU -> "Akhir pekan";
        };
        System.out.println(tipe);

        // Loop semua nilai enum
        for (Hari h : Hari.values()) {
            System.out.println(h.ordinal() + ": " + h);
        }

        // Konversi String ke enum
        Hari senin = Hari.valueOf("SENIN");
        System.out.println(senin);
    }

}
