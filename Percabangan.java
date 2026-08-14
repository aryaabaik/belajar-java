public class Percabangan {
    public static void main(String[] args) {
        System.out.println("Percabangan IF - Satu Kondisi");
        System.out.println();
        int nilai = 85;
        if (nilai >= 70) {
            System.out.println("Selamat, Anda lulus!");
        }
        // Jika nilai < 70, tidak ada yang dicetak
        System.out.println("<======================>");
        System.out.println();
        System.out.println("Percabangan IF-ELSE - Dua Kondisi");
        int nilai2 = 89;
        if (nilai2 >= 70) {
            System.out.println("Selamat, Anda lulus!");
        } else {
            System.out.println("Maaf, Anda tidak lulus.");
        }

        System.out.println();
        System.out.println("<======================>");
        System.out.println();
        System.out.println("Percabangan IF-ELSE IF-ELSE - Banyak Kondisi");
        int nilai3 = 90;
        String grade;
        if (nilai3 >= 90) {
            grade = "A";
        } else if (nilai3 >= 80) {
            grade = "B";
        } else if (nilai3 >= 70) {
            grade = "C";
        } else if (nilai3 >= 60) {
            grade = "D";
        } else {
            grade = "E";
        }
        System.out.println("Grade Anda: " + grade);
    }
}
