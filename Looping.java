package PBO_PRAKTIKUM_IFB24_Tugas5;
public class Looping {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            if (i == 9) {
                // pada iterasi terakhir tampilkan 11 dua kali
                System.out.println(11);
                System.out.println(11);
            } else {
                System.out.println(i + 1);
            }
        }
    }
}
