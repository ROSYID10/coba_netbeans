/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembayaranparkir;

/**
 *
 * @author marseng
 */
public abstract class Kendaraan {
    private final String platNomor;
    private long waktuMasuk;
 
    public Kendaraan(String platNomor) {
        this.platNomor = platNomor;
    }
 
    public String getPlatNomor() { return platNomor; }
    public long   getWaktuMasuk() { return waktuMasuk; }
    public void   setWaktuMasuk(long waktuMasuk) { this.waktuMasuk = waktuMasuk; }
 
    // Polymorphism: setiap subclass wajib implementasi sendiri
    public abstract double hitungBiaya(long durasiJam);
 
    public abstract String getJenis();
}
