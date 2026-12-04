/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package id.ac.untidar.klinik.testing;

import id.ac.untidar.klinik.model.Obat;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ModelTest {

    private Obat buatObat() {
        return new Obat("OB-01", "Paracetamol", "500mg", 10000, 10);
    }

    @Test
    void kurangiNegatif() {
        Obat obat = buatObat();
        assertThrows(IllegalArgumentException.class,
                () -> obat.kurangiStok(-1));
        assertEquals(10, obat.getStok());
    }

    @Test
    void kurangiNol() {
        Obat obat = buatObat();
        assertThrows(IllegalArgumentException.class,
                () -> obat.kurangiStok(0));
        assertEquals(10, obat.getStok());
    }

    @Test
    void kurangiSatu() {
        Obat obat = buatObat();
        obat.kurangiStok(1);
        assertEquals(9, obat.getStok());
    }

    @Test
    void kurangiSembilan() {
        Obat obat = buatObat();
        obat.kurangiStok(9);
        assertEquals(1, obat.getStok());
    }

    @Test
    void kurangiSepuluh() {
        Obat obat = buatObat();
        obat.kurangiStok(10);
        assertEquals(0, obat.getStok());
    }

    @Test
    void stokTidakCukup() {
        Obat obat = buatObat();
        assertThrows(IllegalStateException.class,
                () -> obat.kurangiStok(11));
        assertEquals(10, obat.getStok());
    }

    @Test
    void hargaNol() {
        assertThrows(IllegalArgumentException.class,
                () -> new Obat("OB-01", "Paracetamol",
                        "500mg", 0, 10));
    }

    @Test
    void stokAwalNegatif() {
        assertThrows(IllegalArgumentException.class,
                () -> new Obat("OB-01", "Paracetamol",
                        "500mg", 10000, -1));
    }

    @Test
    void tambahNol() {
        Obat obat = buatObat();
        assertThrows(IllegalArgumentException.class,
                () -> obat.tambahStok(0));
        assertEquals(10, obat.getStok());
    }

    @Test
    void tambahValid() {
        Obat obat = buatObat();
        obat.tambahStok(1);
        assertEquals(11, obat.getStok());
    }

    @Test
    void overflowStok() {
        Obat obat = new Obat("OB-01", "Paracetamol",
                "500mg", 10000, Integer.MAX_VALUE);

        assertThrows(ArithmeticException.class,
                () -> obat.tambahStok(1));

        assertEquals(Integer.MAX_VALUE, obat.getStok());
    }
}
