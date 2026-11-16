package com.mycompany.sistem_toko_komputer;

import java.util.ArrayList;
import java.util.Scanner;

// Class utama, mengatur menu CLI dan alur eksekusi program
public class Sistem_Toko_Komputer {

    // Method Overloading 1:mencari unit komputer (String)
    public static void cariKomputer(String nama, ArrayList<Komputer> daftarKomputer) {
        System.out.println("\n--- Hasil Pencarian (Berdasarkan Nama: " + nama + ") ---");
        boolean ditemukan = false;
        for (Komputer k : daftarKomputer) {
            if (k.getNama().equalsIgnoreCase(nama)) {
                System.out.print("- Ditemukan: ");
                k.tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) System.out.println("Komputer dengan nama tersebut tidak ditemukan.");
    }

    // Method Overloading 2:mencari unit komputer (double)
    public static void cariKomputer(double harga, ArrayList<Komputer> daftarKomputer) {
        System.out.println("\n--- Hasil Pencarian (Harga <= Rp " + String.format("%,.0f", harga) + ") ---");
        boolean ditemukan = false;
        for (Komputer k : daftarKomputer) {
            if (k.getHarga() <= harga) {
                System.out.print("- Ditemukan: ");
                k.tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) System.out.println("Tidak ada komputer di bawah atau sama dengan harga tersebut.");
    }

    // Mendemonstrasikan polimorfisme pemanggilan method sesuai jenisnya 
    public static void simulasiUjiCoba(Komputer item) {
        item.caraPakai();
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            TokoKomputer toko = new TokoKomputer("Toko Komputer");

            // Langkah awal:muat data lama file binner(Deserialization)
            toko.muatDataDariFile();
            // saat file kosong , kode akan mengambil data bawaan
            if (toko.getDaftarKomputer().isEmpty()) {
                toko.isiDataDefault();
            }

            boolean isRunning = true;

            System.out.println("<================================================>");
            System.out.println("               <<Toko Komputer>>                  ");
            System.out.println("<================================================>");

            // Perulangan utama menu interaktif
            while (isRunning) {
                System.out.println("\nMenu Utama:");
                System.out.println("1. Tambah Komputer");
                System.out.println("2. Lihat Daftar Komputer & Simulasi");
                System.out.println("3. Cari Komputer");
                System.out.println("4. Manajemen Pelanggan");
                System.out.println("5. Transaksi Penjualan");
                System.out.println("6. Lihat Riwayat Log Transaksi");
                System.out.println("7. Simpan Data");
                System.out.println("8. Muat Data");
                System.out.println("9. Simpan & Keluar");
                System.out.print("Pilih Menu (1-9): ");

                try {
                    int pilihan = Integer.parseInt(scanner.nextLine());

                    switch (pilihan) {
                        case 1 -> {
                            // Input data dan tambahkan ke ArrayList
                            try {
                                System.out.println("\n-- Pilih Jenis Komputer --");
                                System.out.println("1. Laptop");
                                System.out.println("2. PC Desktop");
                                System.out.print("Pilihan (1/2): ");

                                int jenis = Integer.parseInt(scanner.nextLine());

                                if (jenis == 1) {
                                    System.out.print("Masukkan Merk/Nama Laptop: ");
                                } else if (jenis == 2) {
                                    System.out.print("Masukkan Nama Model PC: ");
                                } else {
                                    System.out.println("Pilihan tidak valid.");
                                    break;
                                }

                                String namaBaru = scanner.nextLine();

                                System.out.print("Masukkan Processor dan generasinya: ");
                                String cpuBaru = scanner.nextLine();

                                System.out.print("Masukkan Kartu Grafis: ");
                                String gpuBaru = scanner.nextLine();

                                System.out.print("Masukkan RAM (GB): ");
                                int ramBaru = Integer.parseInt(scanner.nextLine());

                                System.out.print("Masukkan SSD (GB): ");
                                int ssdBaru = Integer.parseInt(scanner.nextLine());

                                System.out.print("Masukkan Harga (Rp): ");
                                double hargaBaru = Double.parseDouble(scanner.nextLine().replace(",", "."));

                                if (jenis == 1) {
                                    System.out.print("Masukkan Kapasitas Baterai (mAh): ");
                                    int baterai = Integer.parseInt(scanner.nextLine());
                                    toko.tambahKomputer(new Laptop(namaBaru, cpuBaru, gpuBaru, ramBaru, ssdBaru, hargaBaru, baterai));
                                } else if (jenis == 2) {
                                    System.out.print("Masukkan Tipe Casing (contoh ATX Mid Tower): ");
                                    String tipeCasing = scanner.nextLine();
                                    toko.tambahKomputer(new PCDesktop(namaBaru, cpuBaru, gpuBaru, ramBaru, ssdBaru, hargaBaru, tipeCasing));
                                }

                                System.out.println("Sukses! Spesifikasi komputer berhasil ditambahkan.");
                            } catch (Exception e) {
                                System.out.println("Gagal menambahkan komputer: " + e.getMessage());
                            }
                        }
                        case 2 -> {
                            // Menampilkan seluruh isi inventaris beserta simulasi polimorfisme & interface
                            ArrayList<Komputer> daftar = toko.getDaftarKomputer();
                            System.out.println("\n--- Daftar Spesifikasi Komputer di Inventaris ---");
                            if (daftar.isEmpty()) {
                                System.out.println("Belum ada komputer yang tersimpan.");
                            } else {
                                for (int i = 0; i < daftar.size(); i++) {
                                    Komputer k = daftar.get(i);
                                    System.out.print((i + 1) + ". ");
                                    k.tampilkanInfo();
                                    simulasiUjiCoba(k);

                                    if (k instanceof DapatDiupgrade) {
                                        DapatDiupgrade itemUpgrade = (DapatDiupgrade) k;
                                        itemUpgrade.upgradeRAM(8);
                                    }

                                    if (k instanceof DapatGaransi) {
                                        DapatGaransi itemGaransi = (DapatGaransi) k;
                                        itemGaransi.klaimGaransi();
                                    }

                                    System.out.println();
                                }
                                System.out.println("* Total Item Komputer: " + Komputer.totalKomputerBerhasilDibuat);
                            }
                            System.out.print("Tekan Enter untuk kembali");
                            scanner.nextLine();
                        }
                        case 3 -> {
                            // Memilih mode pencarian berdasarkan nama atau batas harga
                            System.out.println("\n--- Fitur Cari Komputer ---");
                            System.out.println("1. Cari berdasarkan Nama Teks (String)");
                            System.out.println("2. Cari berdasarkan Batas Harga Maksimal (Double)");
                            System.out.print("Pilih metode pencarian (1/2): ");

                            int modeCari = Integer.parseInt(scanner.nextLine());

                            if (modeCari == 1) {
                                System.out.print("Masukkan Nama/Merk: ");
                                String kataKunci = scanner.nextLine();
                                cariKomputer(kataKunci, toko.getDaftarKomputer());
                            } else if (modeCari == 2) {
                                System.out.print("Masukkan Maksimal Harga (Rp): ");
                                double angkaKunci = Double.parseDouble(scanner.nextLine().replace(",", "."));
                                cariKomputer(angkaKunci, toko.getDaftarKomputer());
                            } else {
                                System.out.println("Pilihan tidak valid.");
                            }

                            System.out.print("\nTekan Enter untuk kembali");
                            scanner.nextLine();
                        }
                        case 4 -> {
                            // Menampilkan pelanggan dari HashMap dan menambah pelanggan baru
                            System.out.println("\n--- Manajemen Pelanggan ---");
                            System.out.println("Daftar Pelanggan Terdaftar:");
                            for (Pelanggan p : toko.getDataPelanggan().values()) {
                                System.out.println("- [" + p.getIdPelanggan() + "] " + p.getNama());
                            }
                            System.out.print("\nTambah pelanggan baru? (y/n): ");
                            String jawab = scanner.nextLine();
                            if (jawab.equalsIgnoreCase("y")) {
                                System.out.print("Masukkan ID Pelanggan (contoh P03): ");
                                String id = scanner.nextLine();
                                System.out.print("Masukkan Nama Pelanggan: ");
                                String nama = scanner.nextLine();
                                toko.tambahPelanggan(new Pelanggan(id, nama));
                                System.out.println("Pelanggan baru berhasil ditambahkan!");
                            }
                        }
                        case 5 -> {
                            // Memproses transaksi pembelian dan mencatatnya ke log_transaksi.txt
                            System.out.println("\n--- Transaksi Penjualan Komputer ---");
                            System.out.print("Masukkan ID Pelanggan (contoh P01): ");
                            String idPelanggan = scanner.nextLine();
                            Pelanggan pelanggan = toko.getDataPelanggan().get(idPelanggan);

                            if (pelanggan == null) {
                                System.out.println("ID Pelanggan tidak ditemukan!");
                                break;
                            }

                            ArrayList<Komputer> daftar = toko.getDaftarKomputer();
                            for (int i = 0; i < daftar.size(); i++) {
                                System.out.println((i + 1) + ". " + daftar.get(i).getNama() + " - Rp " + String.format("%,.0f", daftar.get(i).getHarga()));
                            }
                            System.out.print("Pilih nomor unit komputer yang dibeli: ");
                            int idx = Integer.parseInt(scanner.nextLine()) - 1;

                            if (idx >= 0 && idx < daftar.size()) {
                                TransaksiPenjualan.prosesBeli(pelanggan, daftar.get(idx));
                            } else {
                                System.out.println("Nomor komputer tidak valid!");
                            }
                            System.out.print("\nTekan Enter untuk kembali");
                            scanner.nextLine();
                        }
                        case 6 -> {
                            // Membaca dan mencetak dari file teks (.txt)
                            toko.bacaLogTransaksi();
                            System.out.print("\nTekan Enter untuk kembali");
                            scanner.nextLine();
                        }
                        case 7 -> {
                            // Menyimpan koleksi objek ke file biner (.dat) dengan manual
                            toko.simpanDataKeFile();
                            System.out.print("Tekan Enter untuk kembali");
                            scanner.nextLine();
                        }
                        case 8 -> {
                            // Memuat ulang koleksi objek dari file biner (.dat) dengan manual
                            toko.muatDataDariFile();
                            System.out.print("Tekan Enter untuk kembali");
                            scanner.nextLine();
                        }
                        case 9 -> {
                            // Menyimpan data secara otomatis sebelum menutup aplikasi
                            System.out.println("Menyimpan seluruh data sesi ke penyimpanan...");
                            toko.simpanDataKeFile();
                            System.out.println("Keluar dari sistem...");
                            isRunning = false;
                        }
                        default -> {
                            System.out.println("Pilihan tidak valid. Silakan masukkan angka 1-9.");
                        }
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Input tidak valid! Harap masukkan angka.");
                }
            }
        }
    }
}