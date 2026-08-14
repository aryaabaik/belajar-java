import java.util.ArrayList;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;


public class PredicateExample {
    public static void main(String[] args) {
        System.out.println("======== Predicate<T> — satu parameter, return boolean ========");
        
        Predicate<Integer> isGenap = n -> n % 2 == 0;
        System.out.println(isGenap.test(4));  // true
        System.out.println(isGenap.test(7));  // false

        System.out.println("==============================");
        System.out.println();

        System.out.println("======== Predicate kombinasi ========");

        Predicate<Integer> isPositif = n -> n > 0;
        Predicate<Integer> isGenapDanPositif = isGenap.and(isPositif);
        Predicate<Integer> isGenapAtauPositif = isGenap.or(isPositif);

        System.out.println(isGenapDanPositif.test(2));
        System.out.println(isGenapAtauPositif.test(-3));
        
        System.out.println("======== Function<T, R> — satu parameter, satu return ========");

        Function<String, Integer> panjangNama = s -> s.length();
        Function<String, String>  upper = String::toUpperCase;
        
        System.out.println("String to Integer: " + panjangNama.apply("Aku Arya"));
        System.out.println("UpperCase: " + upper.apply("Aku Arya"));

        System.out.println("======== Function chaining (andThen) ========");
        System.out.println();

        Function<Integer, Integer> kali3 = n -> n * 3;
        Function<Integer, Integer> tambah2 = n -> n + 2;
        Function<Integer, Integer> gabungkan = kali3.andThen(tambah2);

        System.out.println(gabungkan.apply(10));

        System.out.println();

        System.out.println("======== Consumer<T> — satu parameter, tidak ada return (side effect) ========");
        System.out.println();

        Consumer<String> nama = s -> System.out.println("Aku " + s);
        Consumer<Integer> angka = x -> System.out.println(x + " x 2: " + x * 2);
        //Menggunakan ArrayList
        ArrayList<String> example = new ArrayList<>();

        example.add("Budi");
        example.add("Agung");
        example.add("Wildan");
        
        nama.accept("Arya");
        angka.accept(10);
        example.forEach(
            s -> System.out.println(s)
        );



        System.out.println();

        System.out.println("========Supplier<T> — tidak ada parameter, return nilai ========");
        System.out.println();

        Supplier<String> supplier = () -> "Hello World";
        Supplier<Integer> nomor = () -> 2 * 3;
        //Menggunakan Array
        ArrayList<String> siswa = new ArrayList<>();

        siswa.add("Bagus");
        siswa.add("Bagas");
        siswa.add("Bagis");
        
        System.out.println(supplier.get());
        System.out.println(nomor.get());
        for (String s : siswa) {
            System.out.println(s);
        }

        System.out.println();

        System.out.println("========    BiFunction<T, U, R> — dua parameter, satu return    ========");
        System.out.println();
        
        BiFunction<String, Integer, String> ulang = (s, n) -> s.repeat(n);

        System.out.println(ulang.apply("nyahu", 5));

    }
}
