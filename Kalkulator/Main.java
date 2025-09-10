package WEEK3.Kalkulator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Kalkulator kalkulator = new Kalkulator();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Masukkan angka pertama:");
        int a = scanner.nextInt();
        System.out.println("Masukkan angka kedua:");
        int b = scanner.nextInt();

        kalkulator.setA(a);
        kalkulator.setB(b);

        kalkulator.pilihan();
        int pilihan = scanner.nextInt();

        switch (pilihan) {
            case 1:
                System.out.println("Hasil penjumlahan: " + "\n" + a + " + " + b + " = " + kalkulator.tambah());
                break;
            case 2:
                System.out.println("Hasil perkalian: " + "\n" + a + " * " + b + " = " + kalkulator.kali());
                break;
            default:
                System.out.println("Pilihan tidak valid.");
                break;
        }

        scanner.close();
    }
}