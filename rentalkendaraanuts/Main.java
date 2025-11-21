/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rentalkendaraanuts;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Nazwa Kania
 */
public class Main {
    // List untuk menyimpan data (Tampilkan data, Cari data, Ubah data)
    private static ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();
    private static ArrayList<Penyewaan> daftarPenyewaan = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Inisialisasi data awal (contoh Objek) 
        Mobil m1 = new Mobil("B 1234 A", "Toyota Innova", 2020, 4, true); // Object Mobil
        Motor r1 = new Motor("D 5678 B", "Honda Vario", 2022, "Skuter", 150); // Object Motor
        daftarKendaraan.add(m1);
        daftarKendaraan.add(r1);

        int pilihan;
        do {
            tampilkanMenu();
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // Konsumsi newline

            switch (pilihan) {
                case 1:
                    tambahData(); // Tambah data 
                    break;
                case 2:
                    tampilkanData(); // Tampilkan data 
                    break;
                case 3:
                    cariData(); // Cari data 
                    break;
                case 4:
                    ubahData(); // Ubah data (Contoh: ubah status) 
                    break;
                case 5:
                    cekStatusData(); // Cek status data 
                    break;
                case 6:
                    System.out.println("Terima kasih telah menggunakan Aplikasi Rental Kendaraan.");
                    break; // Keluar dari program 
                default:
                    System.out.println("Pilihan tidak valid.");
            }
            System.out.println("------------------------------------------");
        } while (pilihan != 6);
    }
    
    // Method untuk menampilkan menu berbasis teks 
    public static void tampilkanMenu() {
        System.out.println("\n*** MENU APLIKASI RENTAL KENDARAAN ***");
        System.out.println("1. Tambah Data Penyewaan (membuat objek Pelanggan & Penyewaan)");
        System.out.println("2. Tampilkan Semua Kendaraan dan Transaksi");
        System.out.println("3. Cari Kendaraan berdasarkan Plat");
        System.out.println("4. Selesaikan Penyewaan (ubah status Kendaraan)");
        System.out.println("5. Cek Status Ketersediaan Kendaraan");
        System.out.println("6. Keluar dari Program");
    }

    // 1. Tambah Data (membuat objek Pelanggan, memilih Kendaraan, membuat Penyewaan)
    public static void tambahData() {
        System.out.println("\n--- TAMBAH DATA PENYEWAAN ---");
        
        // Input Pelanggan (Composition memerlukan Pelanggan)
        System.out.print("ID Pelanggan: ");
        String idPelanggan = scanner.nextLine();
        System.out.print("Nama Pelanggan: ");
        String nama = scanner.nextLine();
        System.out.print("No Telepon: ");
        String telp = scanner.nextLine();
        Pelanggan p = new Pelanggan(idPelanggan, nama, telp); // Object Pelanggan dibuat

        // Input Kendaraan
        System.out.print("Nomor Plat Kendaraan yang disewa: ");
        String plat = scanner.nextLine();
        Kendaraan k = null;
        for (Kendaraan ken : daftarKendaraan) {
            if (ken.getNoPlat().equalsIgnoreCase(plat) && ken.isTersedia()) {
                k = ken;
                break;
            }
        }

        if (k == null) {
            System.out.println("Kendaraan dengan plat " + plat + " tidak ditemukan atau sedang disewa.");
            return;
        }

        // Input data Penyewaan
        System.out.print("ID Transaksi: ");
        String idTrans = scanner.nextLine();
        System.out.print("Lama Sewa (hari): ");
        int lamaSewa = scanner.nextInt();
        
        // Membuat Object Penyewaan (Composition terjadi di sini)
        Penyewaan sewaBaru = new Penyewaan(idTrans, p, k, lamaSewa);
        daftarPenyewaan.add(sewaBaru);

        System.out.println("Penyewaan berhasil ditambahkan!");
    }

    // 2. Tampilkan Data
    public static void tampilkanData() {
        System.out.println("\n--- DAFTAR SEMUA KENDARAAN ---");
        for (Kendaraan k : daftarKendaraan) {
            // Penerapan Polymorphism: Mobil/Motor menggunakan method getInfoDasar() yang di-override
            System.out.println(k.getInfoDasar() + " | Status: " + (k.isTersedia() ? "TERSEDIA" : "SEDANG DISEWA")); 
        }

        System.out.println("\n--- DAFTAR TRANSAKSI PENYEWAAN ---");
        if (daftarPenyewaan.isEmpty()) {
            System.out.println("Belum ada transaksi penyewaan.");
            return;
        }
        for (Penyewaan s : daftarPenyewaan) {
            s.tampilkanDetailPenyewaan();
        }
    }
    
    // 3. Cari Data
    public static void cariData() {
        System.out.println("\n--- CARI KENDARAAN ---");
        System.out.print("Masukkan Nomor Plat: ");
        String platCari = scanner.nextLine();
        
        for (Kendaraan k : daftarKendaraan) {
            if (k.getNoPlat().equalsIgnoreCase(platCari)) {
                System.out.println("Ditemukan: " + k.getInfoDasar());
                k.cekStatusKetersediaan();
                return;
            }
        }
        System.out.println("Kendaraan dengan plat " + platCari + " tidak ditemukan.");
    }
    
    // 4. Ubah Data (Menyelesaikan Penyewaan)
    public static void ubahData() {
        System.out.println("\n--- SELESAIKAN PENYEWAAN ---");
        System.out.print("Masukkan Nomor Plat Kendaraan yang dikembalikan: ");
        String platKembali = scanner.nextLine();

        Kendaraan k = null;
        for (Kendaraan ken : daftarKendaraan) {
            if (ken.getNoPlat().equalsIgnoreCase(platKembali) && !ken.isTersedia()) {
                k = ken;
                break;
            }
        }

        if (k != null) {
            k.setTersedia(true); // Ubah status kendaraan
            System.out.println("Penyewaan untuk kendaraan " + platKembali + " telah selesai. Status diubah menjadi TERSEDIA.");
        } else {
            System.out.println("Kendaraan tidak sedang disewa atau Nomor Plat salah.");
        }
    }

    // 5. Cek Status Data
    public static void cekStatusData() {
        System.out.println("\n--- CEK STATUS KENDARAAN ---");
        System.out.print("Masukkan Nomor Plat Kendaraan: ");
        String platCek = scanner.nextLine();
        
        for (Kendaraan k : daftarKendaraan) {
            if (k.getNoPlat().equalsIgnoreCase(platCek)) {
                k.cekStatusKetersediaan(); // Memanggil method cekStatusKetersediaan()
                return;
            }
        }
        System.out.println("Kendaraan dengan plat " + platCek + " tidak ditemukan.");
    }
}
