public class ScopeVariable {
    public static void main(String[] args) {
    int x = 10; // x hanya ada di dalam main()

    if (x > 5) {
        int y = 20; // y hanya ada di dalam blok if ini
        System.out.println(x + y); // OK: 30
    }
    // System.out.println(y); ← ERROR! y sudah keluar scope
}

}
