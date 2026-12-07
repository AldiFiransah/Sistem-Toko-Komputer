package com.mycompany.sistem_toko_komputer;

public class Laptop extends Komputer implements DapatGaransi, DapatDiupgrade {
    private static final long serialVersionUID = 1L;
    private int kapasitasBaterai;

    public Laptop(String nama, String processor, String kartuGrafis, int ram, int ssd, double harga, int kapasitasBaterai) throws Exception {
        super(nama, processor, kartuGrafis, ram, ssd, harga);
        if (kapasitasBaterai <= 0) {
            throw new Exception("Kapasitas baterai harus lebih dari 0 mAh.");
        }
        this.kapasitasBaterai = kapasitasBaterai;
    }

    public int getKapasitasBaterai() {
        return kapasitasBaterai;
    }

    @Override
    public String getInfoTeks() {
        return String.format(
                "[Laptop]     %s | CPU: %s | GPU: %s | RAM: %d GB | SSD: %d GB | Baterai: %d mAh | Rp %,.0f",
                this.nama, this.processor, this.kartuGrafis, this.ram, this.ssd, this.kapasitasBaterai, this.harga
        );
    }

    @Override
    public void tampilkanInfo() {
        System.out.println(getInfoTeks());
    }

    @Override
    public void caraPakai() {
        System.out.println("Cara Pakai: Buka layar laptop, tekan tombol power.");
    }

    @Override
    public void klaimGaransi() {
        System.out.println("Status: Garansi resmi laptop aktif.");
    }

    @Override
    public void upgradeRAM(int tambahan) {
        if (tambahan > 0) {
            this.ram += tambahan;
            System.out.println("RAM laptop ditambah menjadi " + this.ram + " GB.");
        }
    }
}