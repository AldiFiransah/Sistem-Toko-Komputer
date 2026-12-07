package com.mycompany.sistem_toko_komputer;

public class PCDesktop extends Komputer implements DapatDiupgrade {
    private static final long serialVersionUID = 1L;
    private String tipeCasing;

    public PCDesktop(String nama, String processor, String kartuGrafis, int ram, int ssd, double harga, String tipeCasing) throws Exception {
        super(nama, processor, kartuGrafis, ram, ssd, harga);
        this.tipeCasing = tipeCasing;
    }

    public String getTipeCasing() {
        return tipeCasing;
    }

    @Override
    public String getInfoTeks() {
        return String.format(
                "[PC Desktop] %s | CPU: %s | GPU: %s | RAM: %d GB | SSD: %d GB | Casing: %s | Rp %,.0f",
                this.nama, this.processor, this.kartuGrafis, this.ram, this.ssd, this.tipeCasing, this.harga
        );
    }

    @Override
    public void tampilkanInfo() {
        System.out.println(getInfoTeks());
    }

    @Override
    public void caraPakai() {
        System.out.println("Cara Pakai: Nyalakan PSU, tekan tombol power casing, lalu nyalakan monitor.");
    }

    @Override
    public void upgradeRAM(int tambahan) {
        if (tambahan > 0) {
            this.ram += tambahan;
            System.out.println("RAM PC Desktop ditambah menjadi " + this.ram + " GB.");
        }
    }
}