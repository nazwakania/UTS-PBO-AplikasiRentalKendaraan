/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rentalkendaraanuts;

/**
 *
 * @author Nazwa Kania
 */

    // Mobil.java (Subclass, menerapkan Inheritance) 
public class Mobil extends Kendaraan {
    // Atribut tambahan Mobil
    private int jumlahPintu;
    private boolean memilikiSupir; // Atribut ke-3

    // Constructor berparameter, memanggil constructor Superclass
    public Mobil(String noPlat, String merek, int tahun, int jumlahPintu, boolean memilikiSupir) {
        super(noPlat, merek, tahun); // Panggil constructor Kendaraan
        this.jumlahPintu = jumlahPintu;
        this.memilikiSupir = memilikiSupir;
    }

    // Getter untuk atribut spesifik Mobil
    public int getJumlahPintu() {
        return jumlahPintu;
    }

    // Method spesifik Mobil
    @Override
    public String getInfoDasar() {
        // Override method Superclass
        String infoSupir = memilikiSupir ? "dengan Supir" : "Lepas Kunci";
        return super.getInfoDasar() + ", Pintu: " + jumlahPintu + ", Layanan: " + infoSupir;
    }

    public double hitungBiayaSewa(int hari) {
        // Method tambahan: hitung biaya sewa
        double biayaDasar = 300000.0;
        double totalBiaya = biayaDasar * hari;
        if (memilikiSupir) {
            totalBiaya += 100000.0 * hari; // Tambahan biaya supir
        }
        return totalBiaya;
    }
}