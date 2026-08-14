public class LatihanOperatorLogika {
    public static void main(String[] args) {
        int umur = 17;
        boolean punyaSIM = false;
        boolean bolehBerkendara = (umur >= 17) && punyaSIM;
        System.out.println(bolehBerkendara ? "Boleh berkendara" : "Tidak boleh berkendara");
    }
}
