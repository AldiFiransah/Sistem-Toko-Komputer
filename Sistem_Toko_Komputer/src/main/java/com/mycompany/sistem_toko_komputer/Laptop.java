package com.mycompany.sistem_toko_komputer;

// Subclass Laptop mewarisi Komputer dan terdapat 2 interface
public class Laptop extends Komputer implements DapatDiupgrade, DapatGaransi {
    private int kapasitasBaterai;

    // Constructor superclass khusus leptop
    public Laptop(String nama, String processor, String gpu, int ram, int ssd, double harga, int kapasitasBaterai) throws Exception {
        super(nama, processor, gpu, ram, ssd, harga);
        if (kapasitasBaterai <= 0) {
            throw new Exception("Kapasitas baterai harus lebih dari 0 mAh!");
        }
        this.kapasitasBaterai = kapasitasBaterai;
    }

    // Menampilkan superclass kapasitas baterai
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("   -> [Tipe: Laptop] Kapasitas Baterai: " + kapasitasBaterai + " mAh");
    }

    // Menyesuaikan penjelasan khusus perangkat portabel
    @Override
    public void caraPakai() {
        System.out.println("Cara Pakai: Buka layar laptop, tekan tombol power, dapat digunakan dengan daya baterai.");
    }

    // Implementasi kontrak upgrade RAM dari interface
    @Override
    public void upgradeRAM(int tambahanRAM) {
        this.ram += tambahanRAM;
        System.out.println("Status: RAM Laptop diupgrade menjadi " + this.ram + " GB.");
    }

    // Implementasi kontrak klaim garansi dari interfaces
    @Override
    public void klaimGaransi() {
        System.out.println("Status: Garansi resmi Laptop aktif selama 2 Tahun.");
    }
}