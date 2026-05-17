package com.hastane.dao;

import com.hastane.entity.RandevuDurum;
import java.sql.*;
import java.sql.*;

public class RandevuDAO {

    private String url = "jdbc:postgresql://localhost:5434/hastane_db";
    private String user = "postgres";
    private String password = "123";

    private Connection baglan() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public boolean randevuDoluMu(int doktorId, String tarih, String saat) {
        String sql = "SELECT COUNT(*) FROM randevu " +
                "WHERE doktor_id = ? " +
                "AND randevu_tarih = ?::DATE " +
                "AND randevu_saat = ?::TIME " +
                "AND durum != 'IPTAL'";

        try (Connection conn = baglan();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, doktorId);
            pstmt.setString(2, tarih);
            pstmt.setString(3, saat);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return false;
    }

    public void randevuKaydet(int hastaId, int doktorId, String tarih, String saat, RandevuDurum durum) {
        String sql = "INSERT INTO randevu (hasta_id, doktor_id, randevu_tarih, randevu_saat, durum) " +
                "VALUES (?, ?, ?::DATE, ?::TIME, ?)";

        try (Connection conn = baglan();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, hastaId);
            pstmt.setInt(2, doktorId);
            pstmt.setString(3, tarih);
            pstmt.setString(4, saat);
            pstmt.setString(5, durum.name()); // ENUM → STRING

            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Kayıt Hatası: " + e.getMessage());
        }
    }

    public void durumGuncelle(int randevuId, RandevuDurum durum) {
        String sql = "UPDATE randevu SET durum = ? WHERE id = ?";

        try (Connection conn = baglan();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, durum.name());
            pstmt.setInt(2, randevuId);

            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Güncelleme Hatası: " + e.getMessage());
        }
    }

    public void randevulariListele() {
        String sql = "SELECT * FROM randevu";

        try (Connection conn = baglan();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | Hasta: " + rs.getInt("hasta_id") +
                                " | Doktor: " + rs.getInt("doktor_id") +
                                " | Tarih: " + rs.getDate("randevu_tarih") +
                                " | Saat: " + rs.getTime("randevu_saat") +
                                " | Durum: " + rs.getString("durum")
                );
            }

        } catch (SQLException e) {
            System.out.println("Listeleme Hatası: " + e.getMessage());
        }
    }
}