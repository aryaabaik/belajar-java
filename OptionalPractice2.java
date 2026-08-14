import java.util.List;
import java.util.Optional;

public class OptionalPractice2 {

    static class Mahasiswa {
        int nim;
        String nama;
        String email;

        Mahasiswa(int nim, String nama, String email) {
            this.nim = nim;
            this.nama = nama;
            this.email = email;
        }
    }

    static Optional<Mahasiswa> cariMahasiswa(List<Mahasiswa> daftar, int nim) {

        return daftar.stream()
                .filter(m -> m.nim == nim)
                .findFirst();
    }

    public static void main(String[] args) {

        List<Mahasiswa> daftar = List.of(
            new Mahasiswa(1234567, "Arya", "arya@gmail.com"),
            new Mahasiswa(1234568, "Budi", "budi@gmail.com"),
            new Mahasiswa(1234569, "Citra", "citra@gmail.com")
        );

        int nimDicari = 1234567;

        Optional<Mahasiswa> hasil =
                cariMahasiswa(daftar, nimDicari);

        String emailFinal = hasil
        .map(m -> m.email)
        .filter(e -> e.contains("gmail.com"))
        .orElse("Email Gmail tidak ditemukan");

        System.out.println(emailFinal);

        hasil.ifPresentOrElse(
            m -> System.out.println("Nama  : " + m.nama),
            () -> System.out.println("Mahasiswa tidak ditemukan")
        );
    }
}