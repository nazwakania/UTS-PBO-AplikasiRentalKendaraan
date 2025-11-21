/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rentalkendaraanuts;

/**
 *
 * @author Nazwa Kania
 */

// Pelanggan.java (Class yang akan dipakai di Penyewaan)
public class Pelanggan {
    // Atribut (Minimal 3 atribut private) [cite: 4]
    private String idPelanggan;
    private String nama;
    private String noTelepon;

    // Constructor berparameter (Minimal 1) 
    public Pelanggan(String idPelanggan, String nama, String noTelepon) {
        this.idPelanggan = idPelanggan;
        this.nama = nama;
        this.noTelepon = noTelepon;
    }

    // Getter/Setter (untuk Encapsulation) 
    public String getNama() {
        return nama;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    // Method Tambahan (Minimal 2) [cite: 4]
    public void displayDataPelanggan() {
        System.out.println("ID Pelanggan: " + idPelanggan);
        System.out.println("Nama: " + nama);
        System.out.println("No. Telp: " + noTelepon);
    }
    
    public String getRingkasan() {
        return nama + " (" + idPelanggan + ")";
    }
}
