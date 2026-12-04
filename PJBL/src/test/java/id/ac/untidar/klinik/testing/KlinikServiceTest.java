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

public class KlinikServiceTest {

    @Test
    void pembayaranGanda() {
        KlinikRepository repo = new MemoryKlinikRepositori();

        KlinikService service = new KlinikService(
                repo, new NotifikasiKonsol("TEST KLINIK"));

        Pasien pasien = new Pasien("RM-001", "Budi",
                LocalDate.of(2000, 5, 12), "Magelang");

        Dokter dokter = new Dokter("D-01", "dr. Andi",
                "andi", "123", "Umum", 50000);

        service.daftarPasien(pasien);
        Antrean a = service.buatAntrean(pasien, dokter);

        // Pembayaran pertama harus berhasil
        assertTrue(service.prosesPembayaran(
                a, 20000, new BayarTunai(100000)));

        // Pembayaran kedua harus ditolak
        assertThrows(IllegalStateException.class,
                () -> service.prosesPembayaran(
                        a, 20000, new BayarTunai(100000)));

        assertEquals("SELESAI", a.getStatus());
    }
}