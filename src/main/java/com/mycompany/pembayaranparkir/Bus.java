/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembayaranparkir;

/**
 *
 * @author marseng
 */
public class Bus extends Kendaraan {
    private static final double TARIF_PER_JAM = 10000;
 
    public Bus(String platNomor) {
        super(platNomor);
    }
 
    @Override
    public double hitungBiaya(long durasiJam) {
        return durasiJam * TARIF_PER_JAM;
    }
 
    @Override
    public String getJenis() { return "Bus"; }
}
