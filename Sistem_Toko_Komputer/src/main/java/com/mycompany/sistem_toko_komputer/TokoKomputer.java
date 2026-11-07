package com.mycompany.sistem_toko_komputer;

import java.util.ArrayList;
import java.util.HashMap;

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

        try {
            this.daftarKomputer.add(new Laptop("Asus ROG Strix", "Intel i7 12th Gen", "RTX 4060", 16, 512, 18000000, 15.6));
            this.daftarKomputer.add(new PCDesktop("PC Gaming Master", "Ryzen 5 5600X", "RTX 3060", 16, 1000, 12500000, "Mid Tower RGB"));
        } catch (Exception e) {}

        this.dataPelanggan.put("CUST001", new Pelanggan("CUST001", "Aldi Firansah Saputra"));
        this.dataPelanggan.put("CUST002", new Pelanggan("CUST002", "A. Husen Fauzi"));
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

    public Pelanggan getPelanggan(String id) { return dataPelanggan.get(id); }
    public Komputer getKomputer(int index) { return daftarKomputer.get(index); }
    public int getJumlahKomputer() { return daftarKomputer.size(); }
}