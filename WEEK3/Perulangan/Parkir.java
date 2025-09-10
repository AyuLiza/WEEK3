package WEEK3.Perulangan;

public class Parkir {
    int biaya;
    String jenisKendaraan;

    public void setJenisKendaraan(String jenisKendaraan) {
        this.jenisKendaraan = jenisKendaraan;
        if (jenisKendaraan.equals("motor")) {
            biaya = 2000;
        } else if (jenisKendaraan.equals("mobil")) {
            biaya = 5000;
        } else {
            System.out.println("Jenis kendaraan tidak valid.");
        }
    }

    public int getBiaya() {
        return biaya;
    }
}