/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_toko_komputer;

public class TransaksiPenjualan {
    public static void prosesTransaksi(Pelanggan pelanggan, Komputer komputer) {
        System.out.println("\n=================================");
        System.out.println("        STRUK TRANSAKSI          ");
        System.out.println("=================================");
        System.out.println("Pembeli  : " + pelanggan.getNama() + " (" + pelanggan.getIdPelanggan() + ")");
        System.out.println("Barang   : " + komputer.getNama());
        System.out.println("Harga    : Rp " + String.format("%,.0f", komputer.getHarga()));
        System.out.println("Status   : Pembelian Berhasil Dicatat!");
        System.out.println("---------------------------------");
        
        komputer.caraPakai();
        
        if (komputer instanceof DapatGaransi) {
            ((DapatGaransi) komputer).klaimGaransi();
        }
        if (komputer instanceof DapatDiupgrade) {
            ((DapatDiupgrade) komputer).upgradeRAM(8);
        }
        System.out.println("=================================");
    }
}