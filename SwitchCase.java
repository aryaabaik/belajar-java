public class SwitchCase {
    public static void main(String[] args) {
                // Switch KLASIK (perlu break!)
        int hari = 3;
        switch (hari) {
            case 1: System.out.println("Senin");  break;
            case 2: System.out.println("Selasa"); break;
            case 3: System.out.println("Rabu");   break;
            case 4: System.out.println("Kamis");  break;
            case 5: System.out.println("Jumat");  break;
            default: System.out.println("Akhir Pekan");
        }

        // Switch EXPRESSION (Java 14+) — lebih modern, tidak perlu break
        String namaHari = switch (hari) {
            case 1 -> "Senin";
            case 2 -> "Selasa";
            case 3 -> "Rabu";
            case 4, 5 -> "Kamis atau Jumat"; // multiple case!
            default -> "Akhir Pekan";
        };
        System.out.println(namaHari); // Rabu

        // Switch dengan yield (multi-baris per case)
        int result = switch (hari) {
            case 1, 7 -> 0;
            default -> {
                int jam = 8;
                yield jam * 60; // yield = return di dalam switch block
            }
        };
        System.out.println(result); // 480 (8 jam * 60 menit)
    }   
}
