package WEEK3.Perulangan;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jumlah hari masuk kampus: ");
        int jumlahHari = scanner.nextInt();

        int totalBiaya = 0;

        for (int i = 0; i < jumlahHari; i++) {
            System.out.print("Hari ke-" + (i + 1) + " (motor/mobil): ");
            String jenisKendaraan = scanner.next();

            Parkir parkir = new Parkir();
            parkir.setJenisKendaraan(jenisKendaraan);
            totalBiaya += parkir.getBiaya();
        }
        System.out.println("Total biaya parkir: Rp" + totalBiaya);

        scanner.close();
    }
}