/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembayaranparkir;
import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author marseng
 */
public class ParkingLot {
    private final Map<String, Kendaraan> kendaraanParkir = new HashMap<>();
 
    public void masuk(Kendaraan v) {
        v.setWaktuMasuk(System.currentTimeMillis());
        kendaraanParkir.put(v.getPlatNomor(), v);
        System.out.printf("[MASUK] %s - %s%n", v.getJenis(), v.getPlatNomor());
    }
 
    public void keluar(String platNomor) {
        Kendaraan v = kendaraanParkir.remove(platNomor);
        if (v == null) {
            System.out.println("Kendaraan tidak ditemukan: " + platNomor);
            return;
        }
        long durasiJam = Math.max(1,
            (System.currentTimeMillis() - v.getWaktuMasuk()) / 3_600_000);
        double biaya = v.hitungBiaya(durasiJam); 
        System.out.printf("[KELUAR] %s - %s | Durasi: %d jam | Biaya: Rp%.0f%n",
            v.getJenis(), platNomor, durasiJam, biaya);
    }
}
