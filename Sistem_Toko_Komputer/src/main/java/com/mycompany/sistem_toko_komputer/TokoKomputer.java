package com.mycompany.sistem_toko_komputer;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class TokoKomputer {
    private String namaToko;
    private LayananService areaService;
    private ArrayList<Komputer> daftarKomputer;
    private HashMap<String, Pelanggan> dataPelanggan;

    public TokoKomputer(String namaToko) {
        this.namaToko = namaToko;
        this.areaService = new LayananService("Pusat Servis & Hardware", 15);
        this.daftarKomputer = new ArrayList<>();
        this.dataPelanggan = new HashMap<>();
        isiDataDefault();
    }

    private void isiDataDefault() {
        try {
            daftarKomputer.add(new Laptop("Asus ROG", "Core i7 Gen 12", "RTX 4060", 16, 512, 18000000, 4000));
            daftarKomputer.add(new Laptop("Acer Swift", "Ryzen 5 5600U", "Radeon", 8, 512, 9000000, 3500));
            daftarKomputer.add(new Laptop("Lenovo Legion", "Core i7 Gen 12", "RTX 3060", 16, 512, 12500000, 5000));
            daftarKomputer.add(new PCDesktop("Rakitan Gaming", "Core i5 Gen 12", "GTX 1650", 16, 512, 7500000, "ATX Mid Tower"));
            daftarKomputer.add(new PCDesktop("Workstation Pro", "Core i9 Gen 13", "RTX 4090", 64, 2048, 45000000, "ATX Full Tower"));
        } catch (Exception e) {
            System.out.println("Gagal mengisi data default: " + e.getMessage());
        }

        dataPelanggan.put("P01", new Pelanggan("P01", "Aldi Firansah"));
        dataPelanggan.put("P02", new Pelanggan("P02", "Budi Santoso"));
    }

    public void bukaToko() {
        System.out.println("\n*** Menginisialisasi sistem " + namaToko + " ***");
        areaService.bukaLayanan();
    }

    public void tambahKomputer(Komputer k) {
        daftarKomputer.add(k);
        System.out.println("Sukses! Komputer berhasil ditambahkan. (Total unit: " + daftarKomputer.size() + ")");
    }

    public void lihatSemuaKomputer() {
        if (daftarKomputer.isEmpty()) {
            System.out.println("Belum ada unit komputer yang tersimpan.");
            return;
        }
        for (int i = 0; i < daftarKomputer.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarKomputer.get(i).tampilkanInfo();
        }
    }

    public void cariKomputer(String kataKunci) throws ProdukTidakDitemukanException {
        System.out.println("Mencari komputer dengan nama/merk: " + kataKunci);
        boolean ditemukan = false;
        for (Komputer k : daftarKomputer) {
            if (k.getNama().equalsIgnoreCase(kataKunci)) {
                k.tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            throw new ProdukTidakDitemukanException("Gagal: Komputer dengan nama '" + kataKunci + "' tidak terdaftar di sistem toko.");
        }
    }

    public void tambahPelanggan(Pelanggan p) {
        dataPelanggan.put(p.getIdPelanggan(), p);
        System.out.println("Berhasil menambahkan pelanggan!");
    }

    public void cariPelanggan(String id) {
        if (dataPelanggan.containsKey(id)) {
            System.out.println("Ditemukan! Nama Pelanggan: " + dataPelanggan.get(id).getNama());
        } else {
            System.out.println("Pelanggan dengan ID '" + id + "' tidak terdaftar.");
        }
    }

    public void lihatSemuaPelanggan() {
        System.out.println("Total Pelanggan Terdaftar: " + dataPelanggan.size());
        for (Pelanggan p : dataPelanggan.values()) {
            System.out.println("- ID: " + p.getIdPelanggan() + " | Nama: " + p.getNama());
        }
    }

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

            this.daftarKomputer = (ArrayList<Komputer>) mesinPembangkit.readObject();
            this.dataPelanggan = (HashMap<String, Pelanggan>) mesinPembangkit.readObject();

            Komputer.totalKomputerBerhasilDibuat = this.daftarKomputer.size();

            mesinPembangkit.close();
            System.out.println("-> [SYSTEM LOG] Data sistem berhasil dimuat ulang (Deserialization) dari data_toko.dat!");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal memuat data: " + e.getMessage());
        }
    }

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

    public String getNamaToko() {
        return this.namaToko;
    }

    public ArrayList<Komputer> getDaftarKomputer() {
        return this.daftarKomputer;
    }

    public HashMap<String, Pelanggan> getDataPelanggan() {
        return this.dataPelanggan;
    }

    public Pelanggan getPelanggan(String id) {
        return dataPelanggan.get(id);
    }

    public Komputer getKomputer(int index) {
        return daftarKomputer.get(index);
    }

    public int getJumlahKomputer() {
        return this.daftarKomputer.size();
    }

    public int getJumlahPelanggan() {
        return this.dataPelanggan.size();
    }

    public String getSemuaKomputerTeks() {
        if (daftarKomputer.isEmpty()) {
            return "Belum ada unit komputer yang tersimpan di toko.";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < daftarKomputer.size(); i++) {
            sb.append(i + 1).append(". ")
              .append(daftarKomputer.get(i).getInfoTeks())
              .append("\n");
        }
        return sb.toString();
    }

    public String cariKomputerLiveTeks(String kataKunci) {
        if (kataKunci == null || kataKunci.trim().isEmpty()) {
            return getSemuaKomputerTeks();
        }
        StringBuilder sb = new StringBuilder();
        int nomor = 1;
        for (Komputer k : daftarKomputer) {
            if (k.getNama().toLowerCase().contains(kataKunci.trim().toLowerCase())) {
                sb.append(nomor++).append(". ")
                  .append(k.getInfoTeks())
                  .append("\n");
            }
        }
        if (sb.length() == 0) {
            return "Tidak ada unit yang cocok dengan kata kunci: \"" + kataKunci + "\"";
        }
        return sb.toString();
    }
    public void setNamaToko(String namaToko) {
    this.namaToko = namaToko;
}

public boolean isIdPelangganTerdaftar(String id) {
    return dataPelanggan.containsKey(id);
}

public ArrayList<Pelanggan> getDaftarPelangganList() {
    return new ArrayList<>(this.dataPelanggan.values());
}

public void hapusKomputer(int index) {
    if (index < 0 || index >= daftarKomputer.size()) {
        throw new IndexOutOfBoundsException("Indeks unit tidak valid.");
    }
    daftarKomputer.remove(index);
    Komputer.totalKomputerBerhasilDibuat = daftarKomputer.size();
}

public Komputer cariKomputerObjek(String nama) throws ProdukTidakDitemukanException {
    for (Komputer k : daftarKomputer) {
        if (k.getNama().equalsIgnoreCase(nama.trim())) {
            return k;
        }
    }
    throw new ProdukTidakDitemukanException(
            "Unit dengan nama '" + nama + "' tidak terdaftar di sistem toko.");
}
}