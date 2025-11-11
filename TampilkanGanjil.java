package PBO_PRAKTIKUM_IFB24_Tugas5;
import java.util.Scanner;
public class TampilkanGanjil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan banyak angka ganjil yang diinginkan: ");
        int n = sc.nextInt();
        int count = 0;
        int cur = 1;
        int sum = 0;
        System.out.print("Angka ganjil: ");
        while (count < n) {
            System.out.print(cur + (count < n-1 ? " " : ""));
            sum += cur;
            cur += 2;
            count++;
        }
        System.out.println();
        System.out.println("Total penjumlahan = " + sum);
        sc.close();
    }
}

