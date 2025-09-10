package WEEK3.Input;

import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Masukkan angka pertama: ");
        int a = scanner.nextInt();
        System.out.println("Angka pertama adalah: " + a);
        scanner.close();
    }
}