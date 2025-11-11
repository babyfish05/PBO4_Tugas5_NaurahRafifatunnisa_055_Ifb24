package PBO_PRAKTIKUM_IFB24_Tugas5;

import java.util.Scanner;

public class Triangale {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan banyak baris: ");
        int rows = sc.nextInt();
        int num = 1;
        for (int r = 1; r <= rows; r++) {
            for (int c = 1; c <= r; c++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
        sc.close();
    }
}

