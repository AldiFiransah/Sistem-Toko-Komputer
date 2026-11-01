package com.mycompany.sistem_toko_komputer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Sistem_Toko_Komputer {

    public static void cariKomputer(String namaDicari, ArrayList<Komputer> daftarKomputer) throws ProdukTidakDitemukanException {
        System.out.println("Mencari komputer dengan nama/merk: " + namaDicari);
        boolean ditemukan = false;

        for (int i = 0; i < daftarKomputer.size(); i++) {
            if (daftarKomputer.get(i).getNama().equalsIgnoreCase(namaDicari)) {
                daftarKomputer.get(i).tampilkanInfo();
                daftarKomputer.get(i).caraPakai();
                daftarKomputer.get(i).hitungBiayaLayanan();
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            throw new ProdukTidakDitemukanException("Gagal: Komputer dengan nama '" + namaDicari + "' tidak terdaftar di sistem toko.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Komputer> daftarKomputer = new ArrayList<>();
        HashMap<String, String> dataPelanggan = new HashMap<>();

        try {
            daftarKomputer.add(new Laptop("Axioo Hype 5", "Ryzen 5 3500U", "Radeon Vega 8", 8, 512, 5500000, 14.0));
            daftarKomputer.add(new PCDesktop("Custom Gaming PC", "Intel i5-12400F", "RTX 3060 12GB", 16, 512, 12000000, "ATX Mid Tower"));
            daftarKomputer.add(new MiniPC("Intel NUC 11", "Intel i7-1165G7", "Intel Iris Xe", 16, 512, 8500000, 1.2));

            dataPelanggan.put("CUST001", "Aldi Firansah");
            dataPelanggan.put("CUST002", "Budi Santoso");
        } catch (Exception e) {
            System.out.println("Gagal menginisialisasi data awal: " + e.getMessage());
        }

        boolean isRunning = true;

        System.out.println("=================================================");
        System.out.println("   SELAMAT DATANG DI SISTEM TOKO KOMPUTER        ");
        System.out.println("=================================================");

        while (isRunning) {
            System.out.println("\nMenu Utama:");
            System.out.println("1. Tambah Komputer Baru (ArrayList)");
            System.out.println("2. Lihat Semua Komputer");
            System.out.println("3. Cari Komputer (Demo Custom Exception)");
            System.out.println("4. Manajemen Pelanggan (Demo HashMap)");
            System.out.println("5. Keluar");
            System.out.print("Pilih Menu (1-5): ");

            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();

                switch (pilihan) {
                    case 1 -> {
                        System.out.println("\nPilih Jenis Komputer:");
                        System.out.println("1. Laptop");
                        System.out.println("2. Mini PC");
                        System.out.println("3. PC Desktop");
                        System.out.print("Pilihan: ");
                        int jenis = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Masukkan Nama Komputer: ");
                        String nama = scanner.nextLine();
                        System.out.print("Masukkan Processor: ");
                        String proc = scanner.nextLine();
                        System.out.print("Masukkan Kartu Grafis: ");
                        String gpu = scanner.nextLine();
                        System.out.print("Masukkan RAM (GB): ");
                        int ram = scanner.nextInt();
                        System.out.print("Masukkan SSD (GB): ");
                        int ssd = scanner.nextInt();
                        System.out.print("Masukkan Harga (Rp): ");
                        double harga = scanner.nextDouble();

                        if (jenis == 1) {
                            System.out.print("Masukkan Ukuran Layar (Inch): ");
                            double layar = scanner.nextDouble();
                            scanner.nextLine();
                            daftarKomputer.add(new Laptop(nama, proc, gpu, ram, ssd, harga, layar));
                        } else if (jenis == 2) {
                            System.out.print("Masukkan Berat (Kg): ");
                            double berat = scanner.nextDouble();
                            scanner.nextLine();
                            daftarKomputer.add(new MiniPC(nama, proc, gpu, ram, ssd, harga, berat));
                        } else if (jenis == 3) {
                            scanner.nextLine();
                            System.out.print("Masukkan Tipe Casing: ");
                            String casing = scanner.nextLine();
                            daftarKomputer.add(new PCDesktop(nama, proc, gpu, ram, ssd, harga, casing));
                        } else {
                            System.out.println("Jenis tidak valid!");
                            break;
                        }

                        System.out.println("Sukses! Komputer berhasil ditambahkan. Total unit: " + daftarKomputer.size());
                    }
                    case 2 -> {
                        System.out.println("\n--- DAFTAR KOMPUTER DI TOKO ---");
                        if (daftarKomputer.isEmpty()) {
                            System.out.println("Belum ada unit komputer yang tersimpan.");
                        } else {
                            for (int i = 0; i < daftarKomputer.size(); i++) {
                                System.out.print((i + 1) + ". ");
                                daftarKomputer.get(i).tampilkanInfo();
                            }
                        }
                    }
                    case 3 -> {
                        System.out.println("\n--- FITUR CARI KOMPUTER ---");
                        System.out.print("Masukkan Nama/Merk Komputer yang dicari: ");
                        String kataKunci = scanner.nextLine();

                        try {
                            cariKomputer(kataKunci, daftarKomputer);
                        } catch (ProdukTidakDitemukanException e) {
                            System.out.println("[PERINGATAN] " + e.getMessage());
                        } finally {
                            System.out.println("-> Sesi pencarian selesai dieksekusi.");
                        }
                    }
                    case 4 -> {
                        System.out.println("\n--- MANAJEMEN PELANGGAN (HASHMAP) ---");
                        System.out.println("1. Tambah Pelanggan Baru");
                        System.out.println("2. Cari Pelanggan via ID");
                        System.out.println("3. Tampilkan Semua Pelanggan");
                        System.out.print("Pilih: ");
                        int menuAnggota = scanner.nextInt();
                        scanner.nextLine();

                        if (menuAnggota == 1) {
                            System.out.print("Masukkan ID Pelanggan (Key): ");
                            String id = scanner.nextLine();
                            System.out.print("Masukkan Nama Lengkap (Value): ");
                            String namaPelanggan = scanner.nextLine();

                            dataPelanggan.put(id, namaPelanggan);
                            System.out.println("Berhasil menambahkan pelanggan!");
                        } else if (menuAnggota == 2) {
                            System.out.print("Masukkan ID Pelanggan yang dicari: ");
                            String searchId = scanner.nextLine();

                            if (dataPelanggan.containsKey(searchId)) {
                                System.out.println("Ditemukan! Nama Pelanggan: " + dataPelanggan.get(searchId));
                            } else {
                                System.out.println("Pelanggan dengan ID '" + searchId + "' tidak terdaftar.");
                            }
                        } else if (menuAnggota == 3) {
                            System.out.println("Total Pelanggan Terdaftar: " + dataPelanggan.size());
                            for (String keyId : dataPelanggan.keySet()) {
                                System.out.println("- ID: " + keyId + " | Nama: " + dataPelanggan.get(keyId));
                            }
                        } else {
                            System.out.println("Opsi pilihan pelanggan tidak valid.");
                        }
                    }
                    case 5 -> {
                        isRunning = false;
                        System.out.println("Keluar dari aplikasi. Terima kasih!");
                    }
                    default -> System.out.println("Pilihan menu tidak valid.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n[FATAL ERROR] Input tidak valid! Anda harus memasukkan angka.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("\n[ERROR SISTEM] Terjadi kesalahan: " + e.getMessage());
            } finally {
                System.out.println("-------------------------------------------------");
            }
        }
        scanner.close();
    }
}