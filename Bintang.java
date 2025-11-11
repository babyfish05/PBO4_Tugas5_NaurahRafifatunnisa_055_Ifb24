package PBO_PRAKTIKUM_IFB24_Tugas5;
public class Bintang {
    public static void main(String[] args) {
        // Half triangle (segitiga kiri bertambah*)
        System.out.println("Half Triangle:");
        int rows = 5;
        for (int r = 1; r <= rows; r++) {
            for (int c = 1; c <= r; c++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Full triangle (simetris)
        System.out.println();
        System.out.println("Full Triangle:");
        int height = 5;
        for (int r = 1; r <= height; r++) {
            // spasi di depan
            for (int s = 1; s <= height - r; s++) System.out.print(" ");
            // bintang
            for (int b = 1; b <= 2 * r - 1; b++) System.out.print("*");
            System.out.println();
        }
    }
}
