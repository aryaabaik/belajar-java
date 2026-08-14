import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileIO {
    public static void main(String[] args) {

        Path path = Path.of("data.txt");

        try {
            Files.writeString(path, "Nama: Arya\nUmur: 20");

            System.out.println("File berhasil dibuat!");

            String isi = Files.readString(path);

            System.out.println("Isi file:");
            System.out.println(isi);

            System.out.println("File ada? " + Files.exists(path));

            

        } catch (IOException e) {
            System.out.println("Terjadi error: " + e.getMessage());
        }
    }
}