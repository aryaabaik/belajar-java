import java.util.List;

public class LambdaAndStreamAPI {
    public static void main(String[] args) {

        List<Integer> angka = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);

        List<Integer> hasil = angka.stream()
                .filter(n -> n % 6 == 0)
                .map(n -> n / 2)
                .toList();

        System.out.println(hasil);
    }
}