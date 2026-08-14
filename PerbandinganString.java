public class PerbandinganString {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "Hello";
        String str3 = new String("Hello");

        System.out.println("Perbandingan String");
        System.out.println("str1 == str2: " + (str1 == str2)); // true, karena str1 dan str2 mengacu pada objek yang sama di pool string
        System.out.println("str1 == str3: " + (str1 == str3)); // false, karena str3 adalah objek baru
        System.out.println("str1.equals(str3): " + str1.equals(str3)); // true, karena isinya sama

        System.out.println("---------------------------------");

        if (str1.equals(str2)) {
            System.out.println("str1 sama dengan str2");
        } else {
            System.out.println("str1 tidak sama dengan str2");
        }

        if (str1.equals(str3)) {
            System.out.println("str1 sama dengan str3");
        } else {
            System.out.println("str1 tidak sama dengan str3");
        }
    }
}