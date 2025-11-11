package PBO_PRAKTIKUM_IFB24_Tugas5;
import java.util.Scanner;
public class PenjumlahanBilangan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Berapa banyak bilangan? ");
        int n = sc.nextInt();
        double sum = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Masukkan bilangan ke-" + i + ": ");
            double v = sc.nextDouble();
            sum += v;
        }
        System.out.println("Total jumlah = " + sum);
        if (n > 0) {
            System.out.println("Rata-rata = " + (sum / n));
        }
        sc.close();
    }
}

