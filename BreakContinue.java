    public class BreakContinue {
        public static void main(String[] args) {
            // BREAK — hentikan loop sepenuhnya
            for (int i = 1; i <= 10; i++) {
                if (i == 6) break;          // berhenti saat i = 6
                System.out.print(i + " ");
            }
            // Output: 1 2 3 4 5
            
            // CONTINUE — lewati iterasi ini, lanjut ke berikutnya
            for (int i = 1; i <= 10; i++) {
                if (i % 2 == 0) continue;  // lewati angka genap
                System.out.print(i + " ");
            }
            // Output: 1 3 5 7 9

            // LABELED BREAK — keluar dari nested loop sekaligus
            outer:
            for (int i = 1; i <= 3; i++) {
                for (int j = 1; j <= 3; j++) {
                    if (i == 2 && j == 2) break outer; // keluar dari KEDUA loop
                    System.out.println(i + "," + j);
                }
            }

        }
    }
