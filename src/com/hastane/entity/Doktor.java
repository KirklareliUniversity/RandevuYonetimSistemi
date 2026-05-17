package com.hastane.entity;

public class Doktor extends Kullanici {
    private String uzmanlikAlani;

    public Doktor(String ad, String tcNo, String uzmanlikAlani) {
        super(ad, tcNo);
        this.uzmanlikAlani = uzmanlikAlani;
    }

    public String getUzmanlikAlani() {
        return uzmanlikAlani;
    }

    public void setUzmanlikAlani(String uzmanlikAlani) {
        this.uzmanlikAlani = uzmanlikAlani;
    }
}