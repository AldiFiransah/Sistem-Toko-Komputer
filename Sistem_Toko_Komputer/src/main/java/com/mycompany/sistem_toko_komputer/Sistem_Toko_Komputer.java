package com.mycompany.sistem_toko_komputer;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Sistem_Toko_Komputer {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TokoKomputer toko = new TokoKomputer("Smart Computer Store Unila");
        toko.bukaToko();

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n=================================");
            System.out.println("   SELAMAT DATANG DI SISTEM TOKO ");
            System.out.println("=================================");
            System.out.println("Menu Utama:");
            System.out.println("1. Tambah Komputer Baru");
            System.out.println("2. Lihat Semua Komputer");
            System.out.println("3. Cari Komputer");
            System.out.println("4. Kelola Pelanggan");
            System.out.println("5. Transaksi Penjualan");
            System.out.println("6. Keluar");
            System.out.print("Pilih Menu (1-6): ");

            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();

                switch (pilihan) {
                    case 1 -> menuTambahKomputer(scanner, toko);
                    case 2 -> {
                        System.out.println("\n--- DAFTAR KOMPUTER DI TOKO ---");
                        toko.lihatSemuaKomputer();
                    }
                    case 3 -> {
                        System.out.println("\n--- FITUR CARI KOMPUTER ---");
                        System.out.print("Masukkan Nama/Merk Komputer yang dicari: ");
                        String kataKunci = scanner.nextLine();
                        try {
                            toko.cariKomputer(kataKunci);
                        } catch (ProdukTidakDitemukanException e) {
                            System.out.println("[PERINGATAN] " + e.getMessage());
                        } finally {
                            System.out.println("-> Sesi pencarian selesai dieksekusi.");
                        }
                    }
                    case 4 -> menuKelolaPelanggan(scanner, toko);
                    case 5 -> menuTransaksi(scanner, toko);
                    case 6 -> {
                        System.out.println("Terima kasih telah menggunakan sistem toko komputer!");
                        isRunning = false;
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
    }

    private static void menuTambahKomputer(Scanner scanner, TokoKomputer toko) throws Exception {
        System.out.println("\nPilih Jenis Komputer:\n1. Laptop\n2. PC Desktop");
        System.out.print("Pilihan: ");
        int jenis = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Masukkan Nama/Merk: ");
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
        scanner.nextLine();

        if (jenis == 1) {
            System.out.print("Masukkan Ukuran Layar (Inch): ");
            double layar = scanner.nextDouble();
            scanner.nextLine();
            toko.tambahKomputer(new Laptop(nama, proc, gpu, ram, ssd, harga, layar));
        } else if (jenis == 2) {
            System.out.print("Masukkan Tipe Casing: ");
            String casing = scanner.nextLine();
            toko.tambahKomputer(new PCDesktop(nama, proc, gpu, ram, ssd, harga, casing));
        } else {
            System.out.println("Jenis tidak valid!");
        }
    }

    private static void menuKelolaPelanggan(Scanner scanner, TokoKomputer toko) {
        System.out.println("\n--- KELOLA PELANGGAN ---");
        System.out.println("1. Tambah Pelanggan\n2. Cari Pelanggan\n3. Lihat Semua Pelanggan");
        System.out.print("Pilih: ");
        int menuP = scanner.nextInt();
        scanner.nextLine();

        if (menuP == 1) {
            System.out.print("Masukkan ID Pelanggan: ");
            String id = scanner.nextLine();
            System.out.print("Masukkan Nama: ");
            String namaP = scanner.nextLine();
            toko.tambahPelanggan(new Pelanggan(id, namaP));
        } else if (menuP == 2) {
            System.out.print("Masukkan ID Pelanggan yg dicari: ");
            toko.cariPelanggan(scanner.nextLine());
        } else if (menuP == 3) {
            toko.lihatSemuaPelanggan();
        }
    }

    private static void menuTransaksi(Scanner scanner, TokoKomputer toko) {
        System.out.println("\n--- SISTEM TRANSAKSI ---");
        System.out.print("Masukkan ID Pelanggan Pembeli: ");
        String idInput = scanner.nextLine();

        Pelanggan pembeli = toko.getPelanggan(idInput);
        if (pembeli == null) {
            System.out.println("Gagal: Pelanggan belum terdaftar di sistem!");
        } else if (toko.getJumlahKomputer() == 0) {
            System.out.println("Gagal: Belum ada unit komputer yang dijual.");
        } else {
            toko.lihatSemuaKomputer();
            System.out.print("Pilih Nomor Komputer yg dibeli: ");
            int noKomputer = scanner.nextInt() - 1;
            scanner.nextLine();

            if (noKomputer >= 0 && noKomputer < toko.getJumlahKomputer()) {
                Komputer itemBeli = toko.getKomputer(noKomputer);
                TransaksiPenjualan.prosesTransaksi(pembeli, itemBeli);
            } else {
                System.out.println("Nomor komputer tidak valid!");
            }
        }
    }
}