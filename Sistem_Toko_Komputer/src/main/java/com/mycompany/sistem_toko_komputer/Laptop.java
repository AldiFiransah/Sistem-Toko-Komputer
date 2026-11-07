package com.mycompany.sistem_toko_komputer;

public class Laptop extends Komputer implements DapatDiupgrade, DapatGaransi {
    private double ukuranLayar;

    public Laptop(String nama, String processor, String gpu, int ram, int ssd, double harga, double ukuranLayar) throws Exception {
        super(nama, processor, gpu, ram, ssd, harga);
        this.ukuranLayar = ukuranLayar;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("   -> [Tipe: Laptop] Layar: " + ukuranLayar + " Inch");
    }

    @Override
    public void caraPakai() {
        System.out.println("Cara Pakai: Buka layar laptop, tekan tombol power di keyboard.");
    }

    @Override
    public void upgradeRAM(int tambahanRAM) {
        this.ram += tambahanRAM;
        System.out.println("Status: RAM Laptop diupgrade menjadi " + this.ram + "GB.");
    }

    @Override
    public void klaimGaransi() {
        System.out.println("Status: Garansi resmi Laptop aktif selama 1 Tahun.");
    }
}