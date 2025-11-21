/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rentalkendaraanuts;

/**
 *
 * @author Nazwa Kania
 */
public class Kendaraan {
    private String noPlat;
    private String merek;
    private int tahun;
    // Atribut tambahan untuk cek status
    private boolean isTersedia; 

    // Constructor berparameter  
    public Kendaraan(String noPlat, String merek, int tahun) {
        this.noPlat = noPlat;
        this.merek = merek;
        this.tahun = tahun;
        this.isTersedia = true; // Default: kendaraan tersedia
    }

    // Getter/Setter (untuk menjaga Encapsulation) 
    public String getNoPlat() {
        return noPlat;
    }

    public boolean isTersedia() {
        return isTersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.isTersedia = tersedia;
    }

    // Method Tambahan (Minimal 2, selain constructor) 
    public String getInfoDasar() {
        // Method untuk menampilkan info kendaraan
        return "Plat: " + noPlat + ", Merek: " + merek + ", Tahun: " + tahun;
    }

    public void cekStatusKetersediaan() {
        // Method untuk cek status data
        String status = isTersedia ? "TERSEDIA" : "SEDANG DISEWA";
        System.out.println("Status Kendaraan (" + noPlat + "): " + status);
    }
}
