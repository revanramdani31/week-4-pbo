package id.ac.polban.service;

import id.ac.polban.model.Pasien;
import id.ac.polban.model.Poliklinik;
import id.ac.polban.model.Tiket;
import java.util.ArrayList;

public class RegistrasiService {
    private ArrayList<Tiket> daftarTiket = new ArrayList<>();

    public Tiket registrasi(Pasien pasien, Poliklinik poli) {
        Tiket tiket = new Tiket(pasien, poli);
        daftarTiket.add(tiket);
        return tiket;
    }

    public void tampilkanSemuaTiket() {
        for (Tiket t : daftarTiket) {
            t.cetakTiket();
        }
    }
}
