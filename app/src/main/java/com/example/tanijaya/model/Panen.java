package com.example.tanijaya.model;

public class Panen {

    private String id_panen;
    private String id_user;
    private String komoditas;
    private String tanggal_panen;
    private String berat;
    private String harga_perkg;
    private String pendapatan;

    public String getId_panen() {
        return id_panen;
    }

    public String getId_user() {
        return id_user;
    }

    public String getKomoditas() {
        return komoditas;
    }

    public String getTanggal_panen() {
        return tanggal_panen;
    }

    public String getBerat() {
        return berat;
    }

    public String getHarga_perkg() {
        return harga_perkg;
    }

    public String getPendapatan() {
        return pendapatan;
    }
}