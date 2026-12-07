package com.mycompany.sistem_toko_komputer;

import java.io.Serializable;

public abstract class Komputer implements Serializable {
    private static final long serialVersionUID = 1L;
    public static int totalKomputerBerhasilDibuat = 0;

    protected String nama;
    protected String processor;
    protected String kartuGrafis;
    protected int ram;
    protected int ssd;
    protected double harga;

    public Komputer(String nama, String processor, String kartuGrafis, int ram, int ssd, double harga) throws Exception {
        if (ram <= 0 || ssd <= 0 || harga < 0) {
            throw new Exception("RAM, SSD, dan harga tidak valid.");
        }
        this.nama = nama;
        this.processor = processor;
        this.kartuGrafis = kartuGrafis;
        this.ram = ram;
        this.ssd = ssd;
        this.harga = harga;
        totalKomputerBerhasilDibuat++;
    }

    public String getNama() {
        return nama;
    }

    public String getProcessor() {
        return processor;
    }

    public String getKartuGrafis() {
        return kartuGrafis;
    }

    public int getRam() {
        return ram;
    }

    public int getSsd() {
        return ssd;
    }

    public double getHarga() {
        return harga;
    }

    public String getInfoTeks() {
        return String.format(
                "%s | CPU: %s | GPU: %s | RAM: %d GB | SSD: %d GB | Rp %,.0f",
                this.nama, this.processor, this.kartuGrafis, this.ram, this.ssd, this.harga
        );
    }

    public abstract void tampilkanInfo();

    public abstract void caraPakai();
}