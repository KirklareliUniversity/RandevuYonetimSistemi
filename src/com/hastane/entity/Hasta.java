package com.hastane.entity;

public class Hasta extends Kullanici {
    private String telefon;

    public Hasta(String ad, String tcNo, String telefon) {
        super(ad, tcNo);
        this.telefon = telefon;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }
}