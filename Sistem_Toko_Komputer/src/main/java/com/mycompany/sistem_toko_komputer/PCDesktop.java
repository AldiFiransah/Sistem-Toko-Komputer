package com.mycompany.sistem_toko_komputer;

// Subclass PCDesktop mewarisi Komputer serta menerapkan interface upgrade & garansi
public class PCDesktop extends Komputer implements DapatDiupgrade, DapatGaransi {
    private String tipeCasing;

    // Constructor memanggil superclass menyimpan data
    public PCDesktop(String nama, String processor, String gpu, int ram, int ssd, double harga, String tipeCasing) throws Exception {
        super(nama, processor, gpu, ram, ssd, harga);
        if (tipeCasing == null || tipeCasing.isEmpty()) {
            throw new Exception("Tipe casing tidak boleh kosong!"); //casing computer
        }
        this.tipeCasing = tipeCasing;
    }

    // menampilkan superclass casing pc
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("   -> [Tipe: PC Desktop] Casing: " + tipeCasing);
    }

    //menampilkan cara untuk kshus pc
    @Override
    public void caraPakai() {
        System.out.println("Cara Pakai: Pastikan kabel power terhubung ke stopkontak, lalu tekan tombol power pada casing.");
    }

    // Menambah kapasitas atribut ram yang diwarisi dari Komputer
    @Override
    public void upgradeRAM(int tambahanRAM) {
        this.ram += tambahanRAM;
        System.out.println("Status: RAM PC Desktop diupgrade menjadi " + this.ram + " GB.");
    }

    // status garansi
    @Override
    public void klaimGaransi() {
        System.out.println("Status: Garansi resmi PC Desktop aktif selama 3 Tahun.");
    }
}