package PBO_PRAKTIKUM_IFB24_Tugas5;
public class While {
    public static void main(String[] args) {
        System.out.println("Contoh i++ (post-increment):");
        int i = 0;
        while (i < 3) {
            System.out.println("nilai sebelum/dipakai = " + i);
            // pakai i sebelum increment
            System.out.println("print i++ -> " + (i++));
        }

        System.out.println("\nContoh ++i (pre-increment):");
        int j = 0;
        while (j < 3) {
            // increment dulu, lalu pakai
            System.out.println("print ++j -> " + (++j));
        }
    }
}
