/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pembayaranparkir;

/**
 *
 * @author marseng
 */
public class PembayaranParkir {

    public static void main(String[] args) {
        ParkingLot parkir = new ParkingLot();
 
        // Polymorphism: semua diperlakukan sebagai Vehicle
        Kendaraan mobil = new Mobil("B 1234 AB");
        Kendaraan motor = new Motor("D 5678 CD");
        Kendaraan bus   = new Bus("E 9999 ZZ");
 
        parkir.masuk(mobil);
        parkir.masuk(motor);
        parkir.masuk(bus);
 
        System.out.println();
 
        parkir.keluar("B 1234 AB");
        parkir.keluar("D 5678 CD");
        parkir.keluar("E 9999 ZZ");
    }

}
