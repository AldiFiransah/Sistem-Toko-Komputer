package com.mycompany.sistem_toko_komputer;

public class PCDesktop extends Komputer implements DapatDiupgrade, DapatGaransi {
    private String tipeCasing;

    public PCDesktop(String nama, String processor, String gpu, int ram, int ssd, double harga, String tipeCasing) throws Exception {
        super(nama, processor, gpu, ram, ssd, harga);
        this.tipeCasing = tipeCasing;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("   -> [Tipe: PC Desktop] Casing: " + tipeCasing);
    }

    @Override
    public void caraPakai() {
        System.out.println("Cara Pakai: Pastikan kabel power terhubung ke stopkontak, lalu tekan tombol power di casing.");
    }

    @Override
    public void upgradeRAM(int tambahanRAM) {
        this.ram += tambahanRAM;
        System.out.println("Status: RAM PC Desktop diupgrade menjadi " + this.ram + "GB.");
    }

    @Override
    public void klaimGaransi() {
        System.out.println("Status: Garansi resmi PC Desktop aktif selama 3 Tahun.");
    }
}