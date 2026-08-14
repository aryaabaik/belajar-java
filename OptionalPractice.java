import java.util.List;
import java.util.Optional;

public class OptionalPractice {

    public static void main(String[] args) {

        List<String> mahasiswa = List.of(
            "1234567 - Arya",
            "1234568 - Budi",
            "1234569 - Citra"
        );

        int nimDicari = 1234568;

        Optional<String> hasil = mahasiswa.stream()
                .filter(data -> data.startsWith(String.valueOf(nimDicari)))
                .findFirst();

        String nama = hasil
                .map(data -> data.split(" - ")[1])
                .orElse("Tidak ditemukan");

        System.out.println("Nama mahasiswa: " + nama);
            }

}