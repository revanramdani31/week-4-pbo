package id.ac.polban.model;

public class PasienReguler extends Pasien {
    private String nomorRekamMedis;

    public PasienReguler(String nama, int umur, String nomorRekamMedis) {
        super(nama, umur); // Memanggil konstruktor superclass
        this.nomorRekamMedis = nomorRekamMedis;
    }

    public String getNomorRekamMedis() {
        return nomorRekamMedis;
    }

    @Override
    public void cetakInfo() {
        super.cetakInfo(); // Memanggil metode cetakInfo() dari superclass
        System.out.println("Jenis Pasien: Reguler");
        System.out.println("No. Rekam Medis: " + nomorRekamMedis);
    }
}