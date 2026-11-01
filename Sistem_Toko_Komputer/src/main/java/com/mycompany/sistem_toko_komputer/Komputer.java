package com.mycompany.sistem_toko_komputer;

public abstract class Komputer {
    protected String nama;
    protected String processor;
    protected String kartuGrafis;
    protected int ram;
    protected int ssd;
    protected double harga;

    public Komputer(String nama, String processor, String kartuGrafis, int ram, int ssd, double harga) throws Exception {
        if (harga <= 0) {
            throw new Exception("Harga komputer tidak valid (harus lebih besar dari Rp 0)!");
        }
        if (ram <= 0 || ssd <= 0) {
            throw new Exception("Kapasitas RAM dan SSD harus lebih dari 0!");
        }
        this.nama = nama;
        this.processor = processor;
        this.kartuGrafis = kartuGrafis;
        this.ram = ram;
        this.ssd = ssd;
        this.harga = harga;
    }

    public String getNama() { return this.nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getProcessor() { return this.processor; }
    public void setProcessor(String processor) { this.processor = processor; }

    public String getKartuGrafis() { return this.kartuGrafis; }
    public void setKartuGrafis(String kartuGrafis) { this.kartuGrafis = kartuGrafis; }

    public int getRam() { return this.ram; }
    public void setRam(int ram) { this.ram = ram; }

    public int getSsd() { return this.ssd; }
    public void setSsd(int ssd) { this.ssd = ssd; }

    public double getHarga() { return this.harga; }
    public void setHarga(double harga) { this.harga = harga; }

    public void tampilkanInfo() {
        System.out.printf("Nama: %-22s | CPU: %-15s | GPU: %-15s | RAM: %2d GB | SSD: %4d GB | Harga: Rp %,.0f%n",
                this.nama, this.processor, this.kartuGrafis, this.ram, this.ssd, this.harga);
    }

    public abstract void caraPakai();
    public abstract void hitungBiayaLayanan();
}