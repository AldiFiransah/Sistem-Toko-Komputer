package com.mycompany.sistem_toko_komputer;

import java.io.Serializable;
// Class entitas pelanggan dengan implements Serializable agar ke simpan di hasmad
public class Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;

    // Constructor
    private String idPelanggan;
    private String nama;
    private String email;

    // Getter mengambil id 
    public Pelanggan(String idPelanggan, String nama) {
        this(idPelanggan, nama, "-");
    }

    public Pelanggan(String idPelanggan, String nama, String email) {
        this.idPelanggan = idPelanggan;
        this.nama = nama;
        this.email = email;
    }

    public String getIdPelanggan() { return idPelanggan; }
    public String getNama() { return nama; }
    public String getEmail() { return (email == null || email.isBlank()) ? "-" : email; }
}