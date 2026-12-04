/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package id.ac.untidar.klinik.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class PenyimpananMemori<T> {

    private final List<T> data = new ArrayList<>();

    public void simpan(T objek) {
        data.add(objek);
    }

    public T cari(String id, Function<T, String> ambilId) {
        for (T objek : data) {
            if (ambilId.apply(objek).equalsIgnoreCase(id)) {
                return objek;
            }
        }
        return null;
    }

    public List<T> semua() {
        return new ArrayList<>(data);
    }
}