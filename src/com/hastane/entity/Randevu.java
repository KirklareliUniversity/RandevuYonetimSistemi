package com.hastane.entity;

public class Randevu {
    private Hasta hasta;
    private Doktor doktor;
    private String tarih;
    private String saat;
    private RandevuDurum durum;

    public Randevu(Hasta hasta, Doktor doktor, String tarih, String saat, RandevuDurum durum) {
        this.hasta = hasta;
        this.doktor = doktor;
        this.tarih = tarih;
        this.saat = saat;
        this.durum = durum;
    }

    public Hasta getHasta() { return hasta; }
    public Doktor getDoktor() { return doktor; }
    public String getTarih() { return tarih; }
    public String getSaat() { return saat; }
    public RandevuDurum getDurum() { return durum; }

    public void setDurum(RandevuDurum durum) {
        this.durum = durum;
    }
}