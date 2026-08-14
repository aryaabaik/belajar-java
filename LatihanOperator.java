public class LatihanOperator {
    public static void main(String[] args) {
        System.out.println("Operator Increment dan Decrement"); 
        System.out.println("<=======================>");
        System.out.println("Post Increment");
        int x = 5;
        // POST-increment: pakai nilai dulu, baru tambah
        System.out.println(x++); // 5 ← nilai x ditampilkan dulu, baru ditambah 1
        System.out.println(x); // 6 ← nilai x sekarang 6
        System.out.println("---------------------------------");
        System.out.println("Pre Increment");
        int y = 5;
        // PRE-increment: tambah dulu, baru pakai nilai
        System.out.println(++y); // 6 ← nilai y ditambah 1 dulu, baru ditampilkan
        System.out.println(y);   // 6

    }
}
