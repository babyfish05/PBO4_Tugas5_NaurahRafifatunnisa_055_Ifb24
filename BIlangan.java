package PBO_PRAKTIKUM_IFB24_Tugas5;
 import java.util.Scanner;
public class BIlangan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Berapa banyak bilangan yang akan dimasukkan? ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Jumlah harus > 0");
            return;
        }
        System.out.print("Masukkan bilangan ke-1: ");
        int first = sc.nextInt();
        int max = first;
        int min = first;
        for (int i = 2; i <= n; i++) {
            System.out.print("Masukkan bilangan ke-" + i + ": ");
            int x = sc.nextInt();
            if (x > max) max = x;
            if (x < min) min = x;
        }
        System.out.println("Nilai terbesar = " + max);
        System.out.println("Nilai terkecil = " + min);
        sc.close();
    }
}

