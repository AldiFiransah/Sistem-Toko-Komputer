package com.mycompany.sistem_toko_komputer;

public abstract class Komputer {
    protected String nama;
    protected String processor;
    protected String gpu;
    protected int ram;
    protected int ssd;
    protected double harga;

    public Komputer(String nama, String processor, String gpu, int ram, int ssd, double harga) throws Exception {
        if (harga <= 0) {
            throw new Exception("Harga komputer tidak valid (harus lebih besar dari Rp 0)!");
        }
        this.nama = nama;
        this.processor = processor;
        this.gpu = gpu;
        this.ram = ram;
        this.ssd = ssd;
        this.harga = harga;
    }

    public String getNama() { return nama; }
    public double getHarga() { return harga; }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama + " | Proc: " + processor + " | GPU: " + gpu + 
                           " | RAM: " + ram + "GB | SSD: " + ssd + "GB | Harga: Rp " + String.format("%,.0f", harga));
    }

    public abstract void caraPakai();
}