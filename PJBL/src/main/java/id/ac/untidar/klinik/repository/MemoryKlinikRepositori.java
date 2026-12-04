/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.untidar.klinik.repository;

import id.ac.untidar.klinik.model.*;
import java.util.List;

public class MemoryKlinikRepositori implements KlinikRepository {

    private final PenyimpananMemori<Pasien> daftarPasien =
            new PenyimpananMemori<>();

    private final PenyimpananMemori<Antrean> daftarAntrean =
            new PenyimpananMemori<>();

    private final PenyimpananMemori<RekamMedis> daftarRM =
            new PenyimpananMemori<>();

    private final PenyimpananMemori<Resep> daftarResep =
            new PenyimpananMemori<>();

    @Override
    public void simpanPasien(Pasien pasien) {
        daftarPasien.simpan(pasien);
    }

    @Override
    public Pasien cariPasien(String noRM) {
        return daftarPasien.cari(noRM, Pasien::getNoRM);
    }

    @Override
    public void simpanAntrean(Antrean antrean) {
        daftarAntrean.simpan(antrean);
    }

    @Override
    public List<Antrean> semuaAntrean() {
        return daftarAntrean.semua();
    }

    @Override
    public void simpanRekamMedis(RekamMedis rm) {
        daftarRM.simpan(rm);
    }

    @Override
    public void simpanResep(Resep resep) {
        daftarResep.simpan(resep);
    }

    @Override
    public Resep cariResep(String idResep) {
        return daftarResep.cari(idResep, Resep::getIdResep);
    }
}
