package com.mycompany.sistem_toko_komputer;

// Class layanan 
public class LayananService {
    private String namaLayanan;
    private int kapasitasHarian;

    // Constructor
    public LayananService(String namaLayanan, int kapasitasHarian) {
        this.namaLayanan = namaLayanan;
        this.kapasitasHarian = kapasitasHarian;
    }

    public void bukaLayanan() {
        System.out.println("- Area Layanan: " + namaLayanan + " dibuka (Kapasitas: " + kapasitasHarian + " unit/hari).");
    }
}