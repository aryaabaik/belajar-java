public class LatihanPerbandingan {
    public static void main(String[] args) {
        int a = 10, b = 3;

        System.out.println("Operator Perbandingan");
        System.out.println("a == b = " + (a == b)); // false
        System.out.println("a != b = " + (a != b)); // true
        System.out.println("a > b = " + (a > b));   // true
        System.out.println("a < b = " + (a < b));   // false
        System.out.println("a >= b = " + (a >= b)); // true
        System.out.println("a <= b = " + (a <= b)); // false

        System.out.println("---------------------------------");

        if (a == b) {
            System.out.println("a sama dengan b");
        } else if (a > b) {
            System.out.println("a lebih besar dari b");
        } else {
            System.out.println("a lebih kecil dari b");
        }
    }
}
