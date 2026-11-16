package com.mycompany.sistem_toko_komputer;

import java.io.Serializable;

// Class entitas pelanggan dengan implements Serializable agar ke simpan di hasmad
public class Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;

    private String idPelanggan;
    private String nama;

    // Constructor
    public Pelanggan(String idPelanggan, String nama) {
        this.idPelanggan = idPelanggan;
        this.nama = nama;
    }

    // Getter mengambil id 
    public String getIdPelanggan() {
        return idPelanggan;
    }

    public String getNama() {
        return nama;
    }
}