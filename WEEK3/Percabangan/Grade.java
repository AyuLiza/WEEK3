package WEEK3.Percabangan;

public class Grade {
    int nilai;

    public void setNilai(int nilai) {
        this.nilai = nilai;
    }

    public String getKeterangan() {
        if (nilai >= 85) {
            return "A";
        } else if (nilai >= 70) {
            return "B";
        } else if (nilai >= 60) {
            return "C";
        } else if (nilai >= 50) {
            return "D";
        } else {
            return "E";
        }
    }

    public boolean isLulus() {
        return nilai >= 60;
    }
}