import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileIO1 {
    public static void main(String[] args) {

        Path path = Path.of("siswa.txt");

        try {
            Files.writeString(
                path,
                "Nama: Arya\nUmur: 20\nNIM: 1234567\nAlamat: Jakarta"
            );

            System.out.println("File Telah Dibuat Silahkan Cek");

            System.out.println("File ada? " + Files.exists(path));

            // Tambahkan IPK
            Files.writeString(
                path,
                "\nIPK: 3.75",
                StandardOpenOption.APPEND
            );

            // BARU baca file
            String isi = Files.readString(path);

            System.out.println("Isi File:");
            System.out.println(isi);

        } catch (IOException e) {
            System.out.println("Terjadi Error: " + e.getMessage());
        }
    }
}