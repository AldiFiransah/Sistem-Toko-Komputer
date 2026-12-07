package com.mycompany.sistem_toko_komputer;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Komputer implements Serializable {
    private static final long serialVersionUID = 1L;
    public static int totalKomputerBerhasilDibuat = 0;

    protected String nama;
    protected String processor;
    protected String kartuGrafis;
    protected int ram;
    protected int ssd;
    protected double harga;

    protected String kategori = "Umum";
    protected LocalDate tanggalMasuk;
    protected String catatan = "-";
    protected boolean siapJual = true;

    public Komputer(String nama, String processor, String kartuGrafis, int ram, int ssd, double harga) throws Exception {
        if (ram <= 0 || ssd <= 0 || harga < 0) {
            throw new IllegalArgumentException("RAM dan SSD harus > 0, harga tidak boleh negatif.");
        }
        this.nama = nama;
        this.processor = processor;
        this.kartuGrafis = kartuGrafis;
        this.ram = ram;
        this.ssd = ssd;
        this.harga = harga;
        totalKomputerBerhasilDibuat++;
    }

    public String getNama() { return nama; }
    public String getProcessor() { return processor; }
    public String getKartuGrafis() { return kartuGrafis; }
    public int getRam() { return ram; }
    public int getSsd() { return ssd; }
    public double getHarga() { return harga; }

    public String getKategori() { return (kategori == null) ? "Umum" : kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public LocalDate getTanggalMasuk() { return tanggalMasuk; }
    public void setTanggalMasuk(LocalDate tanggalMasuk) { this.tanggalMasuk = tanggalMasuk; }

    public String getCatatan() { return (catatan == null || catatan.isBlank()) ? "-" : catatan; }
    public void setCatatan(String catatan) { this.catatan = catatan; }

    public boolean isSiapJual() { return siapJual; }
    public void setSiapJual(boolean siapJual) { this.siapJual = siapJual; }

    public String getInfoTeks() {
        return String.format(
                "%s | CPU: %s | GPU: %s | RAM: %d GB | SSD: %d GB | Rp %,.0f",
                this.nama, this.processor, this.kartuGrafis, this.ram, this.ssd, this.harga
        );
    }

    public String getDetailLengkap() {
        String tgl = (tanggalMasuk != null) ? tanggalMasuk.toString() : "-";
        String status = siapJual ? "Siap dijual" : "Arsip / display";
        return getInfoTeks()
                + "\nKategori     : " + getKategori()
                + "\nTanggal Masuk: " + tgl
                + "\nStatus       : " + status
                + "\nCatatan      : " + getCatatan();
    }

    public abstract void tampilkanInfo();
    public abstract void caraPakai();
}