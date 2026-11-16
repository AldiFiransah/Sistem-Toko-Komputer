package com.mycompany.sistem_toko_komputer;

import java.io.FileWriter;
import java.io.IOException;

// Class relasi asosiasi antara Pelanggan dan Komputer
public class TransaksiPenjualan {
    public static void prosesBeli(Pelanggan pelanggan, Komputer komputer) {
        System.out.println("\n===== STRUK TRANSAKSI PENJUALAN =====");
        System.out.println("Pelanggan : " + pelanggan.getNama() + " (" + pelanggan.getIdPelanggan() + ")");
        System.out.println("Unit      : " + komputer.getNama());
        System.out.printf("Harga     : Rp %,.0f%n", komputer.getHarga());
        System.out.println("Status    : Transaksi berhasil dicatat di sistem.");

        komputer.caraPakai();

        if (komputer instanceof DapatGaransi) {
            ((DapatGaransi) komputer).klaimGaransi();
        }
        System.out.println("=====================================");

        // FILE I/O WRITE
        try {
            FileWriter pipaTulis = new FileWriter("log_transaksi.txt", true);
            String log = String.format("Pelanggan: %s (%s) | Unit: %s | Harga: Rp %,.0f\n",
                    pelanggan.getNama(), pelanggan.getIdPelanggan(), komputer.getNama(), komputer.getHarga());
            pipaTulis.write(log);
            pipaTulis.close();
            System.out.println("-> [FILE LOG] Riwayat transaksi berhasil ditulis ke log_transaksi.txt");
        } catch (IOException e) {
            System.out.println("-> [ERROR] Gagal menulis log transaksi ke file: " + e.getMessage());
        }
    }
}