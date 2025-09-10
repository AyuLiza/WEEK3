package WEEK3.Kalkulator;

public class Kalkulator {
    int a, b;

    public void setA(int a) {
        this.a = a;
    }

    public void setB(int b) {
        this.b = b;
    }

    public int tambah() {
        return a + b;
    }

    public int kali() {
        return a * b;
    }

    public void pilihan() {
        System.out.println("Pilihan operasi : ");
        System.out.println("1. Penjumlahan");
        System.out.println("2. Perkalian");
        System.out.println("Masukan pilihan anda (1/2) : ");
    }
}
