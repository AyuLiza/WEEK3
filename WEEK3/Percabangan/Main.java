package WEEK3.Percabangan;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Grade grade = new Grade();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nilai: ");
        int nilai = scanner.nextInt();
        grade.setNilai(nilai);

        System.out.println("Keterangan: " + grade.getKeterangan());

        if (grade.isLulus()) {
            System.out.println("Anda LULUS!");
        } else {
            System.out.println("Anda TIDAK LULUS!");
        }

        scanner.close();
    }
}