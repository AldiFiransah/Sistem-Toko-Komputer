package com.mycompany.sistem_toko_komputer;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

// Class pengelola struktur data koleksi ArrayList & HashMap
public class TokoKomputer {
    private String namaToko;
    private ArrayList<Komputer> daftarKomputer;
    private HashMap<String, Pelanggan> dataPelanggan;

    public TokoKomputer(String namaToko) {
        this.namaToko = namaToko;
        this.daftarKomputer = new ArrayList<>();
        this.dataPelanggan = new HashMap<>();
    }

    public String getNamaToko() {
        return namaToko;
    }

    public ArrayList<Komputer> getDaftarKomputer() {
        return daftarKomputer;
    }

    public HashMap<String, Pelanggan> getDataPelanggan() {
        return dataPelanggan;
    }

    // Menambahkan objek komputer ke dalam ArrayList
    public void tambahKomputer(Komputer k) {
        daftarKomputer.add(k);
    }

    // Menambahkan objek pelanggan ke dalam HashMap dengan key idPelanggan
    public void tambahPelanggan(Pelanggan p) {
        dataPelanggan.put(p.getIdPelanggan(), p);
    }

    // Mengisi data awal jika aplikasi baru pertama kali dijalankan
    public void isiDataDefault() {
        try {
            daftarKomputer.add(new Laptop("Asus ROG", "Core i7 Gen 13", "RTX 4060", 16, 512, 18000000, 4000));
            daftarKomputer.add(new Laptop("Acer Swift", "Ryzen 5 Gen 7000", "Radeon", 8, 512, 9000000, 3500));
            daftarKomputer.add(new Laptop("Lenovo LOQ", "Core i5 Gen 12", "RTX 3050", 16, 512, 12500000, 3800));
            daftarKomputer.add(new PCDesktop("Rakitan Gaming", "Core i5 Gen 12", "GTX 1650", 16, 512, 7500000, "ATX Mid Tower"));
            daftarKomputer.add(new PCDesktop("Workstation Pro", "Core i9 Gen 14", "RTX 4090", 64, 2048, 45000000, "ATX Full Tower"));

            dataPelanggan.put("P01", new Pelanggan("P01", "Aldi Firansah"));
            dataPelanggan.put("P02", new Pelanggan("P02", "Budi Santoso"));
        } catch (Exception e) {
            System.out.println("Gagal mengisi data default: " + e.getMessage());
        }
    }

    // OBJECT SERIALIZATION: membekukan ArrayList & HashMap
    public void simpanDataKeFile() {
        try {
            FileOutputStream fileKeluar = new FileOutputStream("data_toko.dat");
            ObjectOutputStream mesinPembeku = new ObjectOutputStream(fileKeluar);

            mesinPembeku.writeObject(this.daftarKomputer);
            mesinPembeku.writeObject(this.dataPelanggan);

            mesinPembeku.close();
            System.out.println("-> [SYSTEM LOG] Seluruh data berhasil disimpan (Serialization) ke dalam file data_toko.dat!");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal menyimpan data: " + e.getMessage());
        }
    }

    // OBJECT DESERIALIZATION: membaca file biner lalu kembali ke memori
    @SuppressWarnings("unchecked")
    public void muatDataDariFile() {
        try {
            File cekFile = new File("data_toko.dat");
            if (!cekFile.exists()) {
                System.out.println("-> [SYSTEM LOG] File data_toko.dat belum ditemukan. Memuat data default awal...");
                return;
            }

            FileInputStream fileMasuk = new FileInputStream(cekFile);
            ObjectInputStream mesinPembangkit = new ObjectInputStream(fileMasuk);

            // Casting urutan byte
            this.daftarKomputer = (ArrayList<Komputer>) mesinPembangkit.readObject();
            this.dataPelanggan = (HashMap<String, Pelanggan>) mesinPembangkit.readObject();

            // Menyinkronkan ulang variabel static 
            Komputer.totalKomputerBerhasilDibuat = this.daftarKomputer.size();

            mesinPembangkit.close();
            System.out.println("-> [SYSTEM LOG] Data sistem berhasil dimuat ulang (Deserialization) dari data_toko.dat!");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal memuat data: " + e.getMessage());
        }
    }

    // FILE I/O READ: membaca riwayat transaksi
    public void bacaLogTransaksi() {
        System.out.println("\n--- Riwayat Log Transaksi (log_transaksi.txt) ---");
        try {
            File fileLog = new File("log_transaksi.txt");
            if (!fileLog.exists()) {
                System.out.println("Belum ada catatan transaksi di file log.");
                return;
            }
            Scanner mesinBaca = new Scanner(fileLog);
            while (mesinBaca.hasNextLine()) {
                System.out.println(mesinBaca.nextLine());
            }
            mesinBaca.close();
        } catch (FileNotFoundException e) {
            System.out.println("Gagal membuka file log: " + e.getMessage());
        }
    }
}