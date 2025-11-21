/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rentalkendaraanuts;

/**
 *
 * @author Nazwa Kania
 */
public class Penyewaan {
    // Atribut (Minimal 3 atribut private) [cite: 4]
    private String idTransaksi;
    private Pelanggan penyewa; // Composition: Penyewaan memiliki Pelanggan
    private Kendaraan kendaraan; // Composition: Penyewaan memiliki Kendaraan
    private int lamaSewaHari;
    private double totalBiaya;

    // Constructor berparameter (Minimal 1) 
    // Kendaraan dan Pelanggan harus ada saat objek Penyewaan dibuat (Composition)
    public Penyewaan(String idTransaksi, Pelanggan penyewa, Kendaraan kendaraan, int lamaSewaHari) {
        this.idTransaksi = idTransaksi;
        this.penyewa = penyewa;
        this.kendaraan = kendaraan;
        this.lamaSewaHari = lamaSewaHari;
        
        // Method untuk menghitung biaya (Contoh method tambahan)
        this.totalBiaya = hitungBiaya();
        // Set status kendaraan menjadi tidak tersedia
        kendaraan.setTersedia(false); 
    }

    // Getter untuk Encapsulation
    public String getIdTransaksi() {
        return idTransaksi;
    }

    // Method Tambahan (Minimal 2)
    private double hitungBiaya() {
        // Logika sederhana: Biaya motor vs mobil
        if (kendaraan instanceof Mobil) {
            // Downcasting untuk memanggil method spesifik Mobil
            return ((Mobil) kendaraan).hitungBiayaSewa(lamaSewaHari);
        } else if (kendaraan instanceof Motor) {
            // Downcasting untuk memanggil method spesifik Motor
            return ((Motor) kendaraan).hitungBiayaSewa(lamaSewaHari);
        }
        return 0;
    }

    public void tampilkanDetailPenyewaan() {
        // Menampilkan detail transaksi
        System.out.println("\n*** Detail Transaksi Penyewaan ***");
        System.out.println("ID Transaksi: " + idTransaksi);
        System.out.println("Lama Sewa: " + lamaSewaHari + " hari");
        System.out.println("Total Biaya: Rp" + String.format("%,.0f", totalBiaya));
        System.out.println("--- Data Pelanggan ---");
        penyewa.displayDataPelanggan(); // Memanfaatkan objek Pelanggan
        System.out.println("--- Data Kendaraan ---");
        System.out.println(kendaraan.getInfoDasar()); // Memanfaatkan objek Kendaraan
    }
}
