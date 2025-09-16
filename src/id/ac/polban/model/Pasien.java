package id.ac.polban.model;

public class Pasien {
    private String nama;
    private int umur;
    private static int jumlahPasien = 0;

    public Pasien(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
        jumlahPasien++;
    }

    public String getNama() { return nama; }
    public int getUmur() { return umur; }

    public static int getJumlahPasien() {
        return jumlahPasien;
    }

    public void cetakInfo() {
        System.out.println("Nama Pasien: " + nama);
        System.out.println("Umur: " + umur);
    }
}