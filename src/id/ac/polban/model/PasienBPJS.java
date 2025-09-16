package id.ac.polban.model;

public class PasienBPJS extends Pasien {
    private String nomorBPJS;

    public PasienBPJS(String nama, int umur, String nomorBPJS) {
        super(nama, umur); // Memanggil konstruktor superclass
        this.nomorBPJS = nomorBPJS;
    }

    public String getNomorBPJS() {
        return nomorBPJS;
    }

    @Override
    public void cetakInfo() {
        super.cetakInfo(); // Memanggil metode cetakInfo() dari superclass
        System.out.println("Jenis Pasien: BPJS");
        System.out.println("No. BPJS: " + nomorBPJS);
    }
}