/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rentalkendaraanuts;

/**
 *
 * @author Nazwa Kania
 */
    // Motor.java (Subclass, menerapkan Inheritance) 
public class Motor extends Kendaraan {
    // Atribut tambahan Motor
    private String tipeMotor;
    private int kapasitasMesinCC; // Atribut ke-3

    // Constructor berparameter, memanggil constructor Superclass
    public Motor(String noPlat, String merek, int tahun, String tipeMotor, int kapasitasMesinCC) {
        super(noPlat, merek, tahun); // Panggil constructor Kendaraan
        this.tipeMotor = tipeMotor;
        this.kapasitasMesinCC = kapasitasMesinCC;
    }

    // Getter untuk atribut spesifik Motor
    public String getTipeMotor() {
        return tipeMotor;
    }

    // Method spesifik Motor
    @Override
    public String getInfoDasar() {
        // Override method Superclass
        return super.getInfoDasar() + ", Tipe: " + tipeMotor + ", CC: " + kapasitasMesinCC;
    }

    public double hitungBiayaSewa(int hari) {
        // Method tambahan: hitung biaya sewa
        double biayaDasar = 80000.0;
        return biayaDasar * hari;
    }
}
