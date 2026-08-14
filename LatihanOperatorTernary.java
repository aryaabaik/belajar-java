public class LatihanOperatorTernary {
    public static void main(String[] args) {
        // Format: kondisi ? nilai_jika_true : nilai_jika_false
    int nilai = 100;
    String status = (nilai >= 70) ? "Lulus" : "Tidak Lulus";
    System.out.println(status); // Lulus

    // Ternary bersarang (hindari jika lebih dari 2 level — susah dibaca)
    String grade = (nilai>= 100) ? "S" : (nilai >= 90) ? "A" : (nilai >= 80) ? "B" : (nilai >= 70) ? "C" : "D";
    System.out.println("Grade: " + grade); // S

    }
}
