/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package id.ac.untidar.klinik.testing;

import id.ac.untidar.klinik.model.*;
import id.ac.untidar.klinik.payment.*;
import id.ac.untidar.klinik.repository.*;
import id.ac.untidar.klinik.service.*;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class KlinikIntegrationTest {

    private static class Data {
        final KlinikRepository repo =
                new MemoryKlinikRepositori();

        final KlinikService klinik = new KlinikService(
                repo, new NotifikasiKonsol("TEST KLINIK"));

        final FarmasiService farmasi = new FarmasiService(
                repo, new KatalogObat("Apotek Utama"),
                new NotifikasiKonsol("TEST FARMASI"));

        final Obat obat = new Obat(
                "OB-01", "Paracetamol", "3x1", 10000, 50);

        final Pasien pasien = new Pasien(
                "RM-001", "Budi Santoso",
                LocalDate.of(2000, 5, 12), "Magelang");

        final Dokter dokter = new Dokter(
                "D-01", "dr. Andi", "andi",
                "123", "Umum", 50000);

        final RekamMedis rm = new RekamMedis(
                "RM-UJI-01", pasien, dokter,
                "Demam", "Febris");

        final Antrean antrean;

        Data() {
            klinik.daftarPasien(pasien);
            antrean = klinik.buatAntrean(pasien, dokter);
            klinik.catatRekamMedis(rm);
            antrean.ubahStatus("DIPERIKSA");
            farmasi.tambahObatKatalog(obat);
        }

        Resep buatResep(int jumlah) {
            Resep r = new Resep("RSP-01");
            r.tambahItem(obat, jumlah);
            farmasi.terbitkanResep(rm, r);
            return r;
        }
    }

    @Test
    void integrasiKlinikFarmasiPembayaran() {
        Data d = new Data();
        Resep r = d.buatResep(2);

        d.farmasi.selesaikanResep(r.getIdResep());

        assertEquals(48, d.obat.getStok());
        assertEquals("SELESAI", r.getStatusSiap());
        assertSame(r, d.repo.cariResep(r.getIdResep()));
        assertSame(r, d.rm.getResep());

        assertEquals(70000,
                d.antrean.hitungTotalTagihan(r.totalObat()));

        assertTrue(d.klinik.prosesPembayaran(
                d.antrean, r.totalObat(),
                new BayarTunai(100000)));

        assertEquals("SELESAI", d.antrean.getStatus());
    }

    @Test
    void integrasiResepStokTidakCukup() {
        Data d = new Data();
        Resep r = d.buatResep(60);

        assertThrows(IllegalStateException.class,
                () -> d.farmasi.selesaikanResep(r.getIdResep()));

        assertEquals(50, d.obat.getStok());
        assertEquals("MENUNGGU", r.getStatusSiap());
        assertEquals("DIPERIKSA", d.antrean.getStatus());
        assertSame(r, d.repo.cariResep(r.getIdResep()));
        assertSame(r, d.rm.getResep());
    }
}