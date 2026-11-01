package com.mycompany.sistem_toko_komputer;

public class PCDesktop extends Komputer implements DapatDiupgrade {
    private String tipeCasing;

    public PCDesktop(String nama, String processor, String kartuGrafis, int ram, int ssd, double harga, String tipeCasing) throws Exception {
        super(nama, processor, kartuGrafis, ram, ssd, harga);
        if (tipeCasing == null || tipeCasing.trim().isEmpty()) {
            throw new Exception("Tipe casing tidak boleh kosong!");
        }
        this.tipeCasing = tipeCasing;
    }

    public String getTipeCasing() { return this.tipeCasing; }
    public void setTipeCasing(String tipeCasing) { this.tipeCasing = tipeCasing; }

    @Override
    public void tampilkanInfo() {
        System.out.print("[PC Desktop] ");
        super.tampilkanInfo();
        System.out.printf("          -> Spesifikasi Tambahan: Tipe Casing %s%n", this.tipeCasing);
    }

    @Override
    public void caraPakai() {
        System.out.println("          -> Info Pakai: Hubungkan kabel daya ke PSU, colok monitor ke GPU, lalu tekan tombol power.");
    }

    @Override
    public void hitungBiayaLayanan() {
        System.out.println("          -> Biaya Layanan Service: Rp 200.000 / unit (termasuk manajemen kabel dan pembersihan).");
    }

    @Override
    public void upgradeRAM(int tambahanRAM) {
        this.ram += tambahanRAM;
        System.out.println("          -> [UPGRADE] Berhasil menambah RAM sebesar " + tambahanRAM + " GB. Total RAM sekarang: " + this.ram + " GB.");
    }
}