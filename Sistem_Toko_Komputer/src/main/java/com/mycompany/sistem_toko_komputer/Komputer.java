package com.mycompany.sistem_toko_komputer;

import java.io.Serializable;

// Superclass abstrak objek dan turunan
public abstract class Komputer implements Serializable {
    // ID versi serialisasi
    private static final long serialVersionUID = 1L;

    // Atribut protected untuk leptop dan pc 
    protected String nama;
    protected String processor;
    protected String kartuGrafis;
    protected int ram;
    protected int ssd;
    protected double harga;

    // Variabel static untuk menghitung ukuran memeory
    public static int totalKomputerBerhasilDibuat = 0;

    // Constructor untuk menginisialisasi spac computer
    public Komputer(String nama, String processor, String kartuGrafis, int ram, int ssd, double harga) {
        this.nama = nama;
        this.processor = processor;
        this.kartuGrafis = kartuGrafis;
        this.ram = ram;
        this.ssd = ssd;

        // untuk mengindari nila 0 atau negatif
        if (harga > 0) {
            this.harga = harga;
        } else {
            System.out.println("Harga tidak valid! Diset ke 0.");
            this.harga = 0;
        }

        totalKomputerBerhasilDibuat++;
    }

    // Kumpulan Getter dan Setter untuk enkapsulasi atribut
    public String getNama() { return this.nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getProcessor() { return this.processor; }
    public void setProcessor(String processor) { this.processor = processor; }

    public String getKartuGrafis() { return this.kartuGrafis; }
    public void setKartuGrafis(String kartuGrafis) { this.kartuGrafis = kartuGrafis; }

    public int getRam() { return this.ram; }
    public void setRam(int ram) {
        if (ram > 0) this.ram = ram;
    }

    public int getSsd() { return this.ssd; }
    public void setSsd(int ssd) {
        if (ssd > 0) this.ssd = ssd;
    }

    public double getHarga() { return this.harga; }
    public void setHarga(double harga) {
        if (harga > 0) {
            this.harga = harga;
        } else {
            System.out.println("Harga tidak valid!");
        }
    }

    // print komputer
    public void tampilkanInfo() {
        System.out.printf("Nama: %-15s | CPU: %-18s | GPU: %-12s | RAM: %-2d GB | SSD: %-4d GB | Harga: Rp %,.0f%n",
                          this.nama, this.processor, this.kartuGrafis, this.ram, this.ssd, this.harga);
    }

    // info penggunaan komputer
    public void caraPakai() {
        System.out.println("          -> Info Pakai: Komputer dinyalakan dengan menekan tombol power.");
    }
}