package id.ac.polban.service;

import java.util.Scanner;
import id.ac.polban.model.Pasien;
import id.ac.polban.model.PasienBPJS;
import id.ac.polban.model.PasienReguler;
import id.ac.polban.model.Poliklinik;
import id.ac.polban.model.Tiket;

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        RegistrasiService service = new RegistrasiService();

        while (true) {
            System.out.println("--- Pendaftaran Pasien ---");

            System.out.print("Masukkan Nama Pasien: ");
            String nama = input.nextLine();

            System.out.print("Masukkan Umur Pasien: ");
            int umur = input.nextInt();
            input.nextLine();

            System.out.println("Pilih Jenis Pasien:");
            System.out.println("1. Reguler");
            System.out.println("2. BPJS");
            System.out.print("Masukkan pilihan (1/2): ");
            int jenisPasien = input.nextInt();
            input.nextLine();

            Pasien pasienBaru;
            if (jenisPasien == 1) {
                System.out.print("Masukkan Nomor Rekam Medis: ");
                String noRm = input.nextLine();
                pasienBaru = new PasienReguler(nama, umur, noRm);
            } else if (jenisPasien == 2) {
                System.out.print("Masukkan Nomor BPJS: ");
                String noBpjs = input.nextLine();
                pasienBaru = new PasienBPJS(nama, umur, noBpjs);
            } else {
                System.out.println("Pilihan tidak valid.");
                continue;
            }

            System.out.println("\nPilih Poliklinik:");
            System.out.println("1. Poli Umum");
            System.out.println("2. Poli Gigi");
            System.out.println("3. Poli Anak");
            System.out.print("Masukkan pilihan (1/2/3): ");
            int pilihanPoli = input.nextInt();
            input.nextLine();

            Poliklinik poliklinikPilihan;
            if (pilihanPoli == 1) {
                poliklinikPilihan = new Poliklinik("Poli Umum");
            } else if (pilihanPoli == 2) {
                poliklinikPilihan = new Poliklinik("Poli Gigi");
            } else if (pilihanPoli == 3) {
                poliklinikPilihan = new Poliklinik("Poli Anak");
            } else {
                System.out.println("Pilihan tidak valid. Silakan coba lagi.");
                continue;
            }

            Tiket tiketBaru = service.registrasi(pasienBaru, poliklinikPilihan);
            tiketBaru.cetakTiket();

            System.out.print("\nApakah Anda ingin membuat tiket lagi? (y/t): ");
            String lagi = input.nextLine();
            if (lagi.equalsIgnoreCase("t")) {
                break;
            }
            System.out.println();
        }

        System.out.println("\n=== Semua Tiket yang Terdaftar ===");
        service.tampilkanSemuaTiket();

        System.out.println("\nTerima kasih telah menggunakan aplikasi.");
        input.close();
    }
}