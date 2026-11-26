
package otokiralama;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Veritabani {
    private static final String URL = "jdbc:sqlite:oto_kiralama.db";

    public static Connection baglan() {
        try {
            return DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.out.println("Bağlantı Hatası: " + e.getMessage());
            return null;
        }
    }

    public static void tablolariOlustur() {
        String musterilerTablosu = "CREATE TABLE IF NOT EXISTS musteriler (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "ad_soyad TEXT NOT NULL, " +
                "telefon TEXT NOT NULL, " +
                "email TEXT, " +
                "ehliyet_no TEXT UNIQUE, " +
                "adres TEXT)";

        String araclarTablosu = "CREATE TABLE IF NOT EXISTS araclar (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "plaka TEXT NOT NULL UNIQUE, " +
                "marka TEXT NOT NULL, " +
                "model TEXT NOT NULL, " +
                "yil INTEGER, " +
                "vites TEXT, " +
                "yakit TEXT, " +
                "km INTEGER, " +
                "gunluk_fiyat REAL NOT NULL, " +
                "durum TEXT DEFAULT 'Boş')"; // Boş, Kirada, Bakımda

        String kiralamalarTablosu = "CREATE TABLE IF NOT EXISTS kiralamalar (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "arac_id INTEGER, " +
                "musteri_id INTEGER, " +
                "baslangic_tarihi TEXT NOT NULL, " +
                "bitis_tarihi TEXT NOT NULL, " +
                "alinan_km INTEGER, " +
                "toplam_ucret REAL NOT NULL, " +
                "depozito REAL DEFAULT 0, " +
                "aktif_mi INTEGER DEFAULT 1, " +
                "FOREIGN KEY(arac_id) REFERENCES araclar(id), " +
                "FOREIGN KEY(musteri_id) REFERENCES musteriler(id))";

        // BAKIMLAR TABLOSU GÜNCELLENDİ (Tür, Maliyet, Durum Eklendi)
        String bakimlarTablosu = "CREATE TABLE IF NOT EXISTS bakimlar (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "arac_id INTEGER, " +
                "baslangic_tarihi TEXT NOT NULL, " +
                "bakim_turu TEXT NOT NULL, " + // Periyodik, Lastik, Onarım
                "aciklama TEXT, " +
                "maliyet REAL, " +
                "durum TEXT DEFAULT 'Devam Ediyor', " + // Devam Ediyor, Tamamlandı
                "FOREIGN KEY(arac_id) REFERENCES araclar(id))";

        try (Connection conn = baglan(); Statement stmt = conn.createStatement()) {
            stmt.execute(musterilerTablosu);
            stmt.execute(araclarTablosu);
            stmt.execute(kiralamalarTablosu);
            stmt.execute(bakimlarTablosu);
            System.out.println("Veritabanı ve tablolar başarıyla hazırlandı.");
        } catch (SQLException e) {
            System.out.println("Tablo oluşturma hatası: " + e.getMessage());
        }
    }
}