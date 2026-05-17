package com.hastane.entity;

public abstract class Kullanici {

    private String ad;
    private String tcNo;

    public Kullanici(String ad, String tcNo) {
        this.ad = ad;
        this.tcNo = tcNo;

    }
    public String getAd()
    {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getTcNo() {
        return tcNo;
    }

    public void setTcNo(String tcNo) {
        this.tcNo = tcNo;
    }
}

