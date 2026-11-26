# 🚗 Oto Kiralama ERP Sistemi (Car Rental ERP System)

Küçük ve orta ölçekli oto kiralama işletmelerinin; araç filolarını, müşteri ilişkilerini (CRM), kiralama süreçlerini ve bakım işlemlerini tek bir merkezden yönetebilmesi için geliştirilmiş **kapsamlı bir masaüstü uygulamasıdır.**

## 🚀 Öne Çıkan Özellikler
*   **Müşteri Yönetimi (CRM):** Müşterilerin ad, telefon, e-posta, ehliyet no ve adres bilgilerinin güvenli bir şekilde kaydedilmesi ve yönetilmesi.
*   **Filo Yönetimi:** Araçların detaylı özellikleri (Plaka, Marka, Model, Yıl, Vites, Yakıt, Güncel KM) ve anlık durum takibi (Boş, Kirada, Bakımda).
*   **Kiralama İşlemleri:** Müşteri ve araç seçimi, tarih bazlı otomatik ücret hesaplama, depozito takibi ve sözleşme oluşturma.
*   **Bakım / Servis Takibi:** Araçların bakıma alınması ve bakım süresince kiralama listesinden otomatik olarak düşürülmesi. Bakım bittiğinde tekrar filoya dahil edilmesi.
*   **Yönetim Paneli (Dashboard):** Anlık araç durum istatistikleri (Toplam Araç, Kirada, Boşta, Bakımda) ve JFreeChart kütüphanesi ile oluşturulmuş **Aylık Kiralama Kazanç Grafiği**.
*   **İlişkisel Veritabanı:** SQLite ve JDBC kullanılarak `Foreign Key` (Yabancı Anahtar) ilişkileriyle güçlendirilmiş veritabanı mimarisi (JOIN sorguları ile).

## 💻 Kullanılan Teknolojiler
*   **Dil:** Java
*   **Arayüz (GUI):** Java Swing & FlatLaf (Modern UI)
*   **Veritabanı:** SQLite / JDBC
*   **Grafik & Raporlama:** JFreeChart
*   **Paketleme:** Uygulama, bağımsız çalışabilen bir `.exe` dosyası olarak paketlenmiştir.

## 🛠️ Kurulum ve Çalıştırma
Projeyi çalıştırmak için bilgisayarınızda Java'nın (JRE veya JDK) kurulu olması yeterlidir.
1. Repoyu bilgisayarınıza indirin.
2. İçindeki `OtoKiralama.exe` dosyasına çift tıklayarak uygulamayı hemen başlatabilirsiniz. 
*(Not: İlk çalıştırmada yanında `oto_kiralama.db` dosyası otomatik olarak oluşturulacaktır).*

---
*Geliştirici: Efe Karaahmetli*
