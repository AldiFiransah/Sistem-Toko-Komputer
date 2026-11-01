package com.mycompany.sistem_toko_komputer;

public class Laptop extends Komputer implements DapatGaransi, DapatDiupgrade {
    private double ukuranLayar;

    public Laptop(String nama, String processor, String kartuGrafis, int ram, int ssd, double harga, double ukuranLayar) throws Exception {
        super(nama, processor, kartuGrafis, ram, ssd, harga);
        if (ukuranLayar <= 0) {
            throw new Exception("Ukuran layar laptop harus lebih dari 0 inch!");
        }
        this.ukuranLayar = ukuranLayar;
    }

    public double getUkuranLayar() { return this.ukuranLayar; }
    public void setUkuranLayar(double ukuranLayar) { this.ukuranLayar = ukuranLayar; }

    @Override
    public void tampilkanInfo() {
        System.out.print("[Laptop]  ");
        super.tampilkanInfo();
        System.out.printf("          -> Spesifikasi Tambahan: Ukuran Layar %.1f Inch%n", this.ukuranLayar);
    }

    @Override
    public void caraPakai() {
        System.out.println("          -> Info Pakai: Laptop portabel, buka layar dan hubungkan ke charger jika daya lemah.");
    }

    @Override
    public void hitungBiayaLayanan() {
        System.out.println("          -> Biaya Layanan Service: Rp 150.000 / unit.");
    }

    @Override
    public void klaimGaransi() {
        System.out.println("          -> [KLAIM GARANSI] Garansi resmi pabrik selama 2 tahun (Part & Service).");
    }

    @Override
    public void upgradeRAM(int tambahanRAM) {
        this.ram += tambahanRAM;
        System.out.println("          -> [UPGRADE] Berhasil menambah RAM sebesar " + tambahanRAM + " GB. Total RAM sekarang: " + this.ram + " GB.");
    }
}