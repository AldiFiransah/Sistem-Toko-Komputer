/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_toko_komputer;

//custom excaption untuk mengatasi tidak ada barnag
public class ProdukTidakDitemukanException extends Exception {
    public ProdukTidakDitemukanException(String message) {
        super(message);
    }
}