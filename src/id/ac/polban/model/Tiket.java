package id.ac.polban.model;

public class Tiket {
    private Pasien pasien;
    private Poliklinik poliklinik;
    private int nomor;

    private static int counter = 1;

    public Tiket(Pasien pasien, Poliklinik poliklinik) {
        this.pasien = pasien;
        this.poliklinik = poliklinik;
        this.nomor = counter++;
    }

    public void cetakTiket() {
        System.out.println("\n=== Tiket Pendaftaran ===");
        System.out.println("No. Antrian: " + nomor);
        pasien.cetakInfo(); // Memanggil cetakInfo() dari objek Pasien
        System.out.println("Poliklinik: " + poliklinik.getNamaPoli());
        System.out.println("=========================");
    }
}