package com.example.menu;

public class Barang {

    String nama;
    int stok;
    String kelayakan;

    public Barang(String nama, int stok, String kelayakan) {
        this.nama = nama;
        this.stok = stok;
        this.kelayakan = kelayakan;
    }

    public String getNama() {
        return nama;
    }

    public int getStok() {
        return stok;
    }

    public String getKelayakan() {
        return kelayakan;
    }

    // SETTER
    public void setStok(int stok) {
        this.stok = stok;
    }

    public void setKelayakan(String kelayakan) {
        this.kelayakan = kelayakan;
    }
}