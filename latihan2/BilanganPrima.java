package latihan2;

public class BilanganPrima {
    public static void main(String[] args) {
        System.out.println("Bilangan prima dari 2 sampai 100:");

        for (int i = 2; i <= 100; i++) {
            boolean prima = true;

            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    prima = false;
                    break;
                }
            }

            if (prima) {
                System.out.print(i + " ");
            }
        }
    }
}