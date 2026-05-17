package com.hastane.service;

import com.hastane.dao.RandevuDAO;
import com.hastane.entity.RandevuDurum;

public class RandevuYonetimServisi {

    private RandevuDAO randevuDAO = new RandevuDAO();

    public void randevuAl(int hastaId, int doktorId, String tarih, String saat) {
        boolean doluMu = randevuDAO.randevuDoluMu(doktorId, tarih, saat);

        if (doluMu) {
            System.out.println("Bu saat dolu!");
        } else {
            randevuDAO.randevuKaydet(hastaId, doktorId, tarih, saat, RandevuDurum.AKTIF);
            System.out.println("Randevu alındı!");
        }
    }

    public void randevuIptalEt(int id) {
        randevuDAO.durumGuncelle(id, RandevuDurum.IPTAL);
    }

    public void randevuTamamla(int id) {
        randevuDAO.durumGuncelle(id, RandevuDurum.TAMAMLANDI);
    }

    public void randevulariGoster() {
        randevuDAO.randevulariListele();
    }
}