# Hastane Randevu Sistemi

Bu proje, Java ve PostgreSQL kullanılarak geliştirilmiş, Nesne Yönelimli Programlama (OOP) prensiplerine ve katmanlı mimariye dayalı bir masaüstü hastane randevu yönetimi uygulamasıdır.

Projenin temel amacı; hastaların dijital ortamda kolayca randevu alabilmesini sağlamak, doktor çalışma saatlerini yönetmek ve en önemlisi **aynı doktora aynı saatte mükerrer (çakışan) randevu alınmasını dinamik olarak önlemektir.**

---

## Kullanılan Teknolojiler ve Araçlar
- **Dil:** Java (JDK 25)
- **Veritabanı:** PostgreSQL (v42.7.11 JDBC Driver)
- **Bağlantı Teknolojisi:** JDBC (Java Database Connectivity)
- **Arayüz Tasarımı:** Java Swing / GUI
- **Geliştirme Ortamı (IDE):** IntelliJ IDEA

---

## Proje Özellikleri & Rol Tabanlı Giriş
Sistem, kullanıcı rollerine ve katmanlı iş mantığına göre dinamik ekranlar sunmaktadır:

### Hasta Paneli (`PatientGUI`)
- Sisteme kayıt olma ve güvenli giriş yapabilme.
- Poliklinik ve doktor seçimi yaparak uygun saatlere randevu oluşturma.
- Aktif ve geçmiş randevularını anlık olarak görüntüleme.

### Yönetici / Doktor Paneli (`DashboardGUI`)
- Dinamik doktor ve hasta yönetimi (Ekleme, silme, güncelleme ve listeleme).
- Doktor çalışma saatlerinin (`RandevuDurum` kontrolü ile) veritabanı üzerinden sisteme işlenmesi.
- Randevu çakışma ve doluluk kontrollerinin otomatik yönetimi.

---

## Proje Yapısı ve Mimari
Proje, kodun okunabilirliği, sürdürülebilirliği ve modülerliği için katmanlı bir paket yapısında (`com.hastane`) kurgulanmıştır:

```text
src/
├── com.hastane/
│   ├── app/             # Uygulamanın başlatıldığı ana paket (MainApp.java)
│   ├── dao/             # Veri erişim katmanı ve SQL sorguları (RandevuDAO.java)
│   ├── entity/          # Temel OOP Nesneleri ve Modeller (Doktor, Hasta, Kullanici, Randevu)
│   ├── gui/             # Java Swing Arayüz Sınıfları (LoginGUI, DashboardGUI, ModernRandevuGUI)
│   └── service/         # İş mantığı ve kontrol süreçleri (RandevuYonetimServisi.java)
├── resources/           # Logo ve görsel materyaller (logo.png)
├── DatabaseConnection.java  # PostgreSQL JDBC bağlantı ayarlarının yapıldığı sınıf
└── Main.java            # Projenin genel giriş noktası
```
## Veritabanı Tasarımı
Projenin veri tutarlılığı ilişkisel veritabanı yönetim sistemi olan PostgreSQL ile sağlanmaktadır. Veritabanı bağlantı lojikleri DatabaseConnection.java sınıfı üzerinden, SQL sorguları ve veri manipülasyonları ise dao (Data Access Object) katmanı üzerinden güvenli bir şekilde yürütülmektedir.

## Giriş Ekranı 
![Login](screenshots/login.png)

## Hasta Randevu Paneli 
![Patient](screenshots/patient.png)

## Yönetim Ekranı
![Admin](screenshots/admin.png)

## Kurulum ve Çalıştırma
### Veritabanı Hazırlığı:

PostgreSQL üzerinde projenize uygun bir veritabanı oluşturun.

Gerekli tabloları (Kullanici, Randevu vb.) veritabanınızda şemaya uygun şekilde yapılandırın.

### Bağlantı Ayarları:

src/DatabaseConnection.java sınıfı içerisindeki veritabanı URL, kullanıcı adı ve şifre alanlarını kendi yerel PostgreSQL bilgilerinizle güncelleyin.

### Bağmlılıkların Kontrolü
Projenin harici kütüphaneler (External Libraries) kısmında postgresql-42.7.11.jar sürücüsünün ekli ve tanımlı olduğundan emin olun.

### Projeyi Çalıştırma:

Projeyi IntelliJ IDEA üzerinden açın ve Main.java ya da MainApp.java dosyasını sağ tıklayarak Run seçeneğiyle başlatın.

## Karşılaşılan Zorluklar & Çözümler
Randevu Çakışmaları: Aynı doktora, aynı tarih ve saat diliminde birden fazla randevu verilmesini engellemek adına; veri tabanına kayıt işlemi (RandevuDAO) gerçekleştirilmeden önce lojik doğrulamalar yapılmış ve çakışmalar sistem seviyesinde engellenmiştir.

Veri Erişimi ve Paketleme: Proje büyüdükçe sınıfların birbirine karışmasını önlemek amacıyla paketleme mimarisine geçilmiş, arayüz (gui) ve veritabanı (dao) kodları tamamen birbirinden izole edilmiştir.

## Projenin Güçlü (İyi) Yönleri
Hatasız Randevu Akışı: Aynı doktor ve saat dilimi için mükerrer kayıt oluşturulması tamamen engellenmiştir.

Veri Güvenliği: Katmanlı mimari (DAO) sayesinde veritabanı sorguları ve arayüz birbirinden ayrılarak güvenli bir yapı kurulmuştur.

Kullanıcı Dostu Arayüz: Swing kütüphanesi ile sade ve anlaşılır bir Dashboard tasarımı yapılmıştır.

Nesne Yönelimli Yaklaşım: Proje tamamen Sınıf-Nesne ilişkisi (Inheritance, Encapsulation) üzerine inşa edilmiştir.

## Projenin Geliştirilmesi Gereken (Zayıf) Yönleri
Görsel Bildirim Eksikliği: Randevu onayında e-posta veya SMS gibi harici bildirim sistemleri henüz entegre edilmemiştir.

Masaüstü Bağımlılığı: Uygulama şimdilik sadece masaüstünde çalışmaktadır, mobil veya web erişimi yoktur.

Veri Analizi: Geçmiş randevulara dair detaylı istatistiksel raporlama (grafikler vb.) henüz eklenmemiştir.

## Gelecekte Yapılabilecek Geliştirmeler
Randevu iptal edildiğinde veya güncellendiğinde ilgili kullanıcılara otomatik e-posta/SMS bildirimi gönderilmesi.

Grafiksel raporlama paneli eklenerek en çok yoğunluk yaşanan polikliniklerin istatistiksel analizlerinin yapılması.

Sistemin web tabanlı mimarilere (Spring Boot veya ASP.NET Core) taşınarak cross-platform hale getirilmesi.

## Geliştiriciler
- Funda Akci
- İrem Hişan
- Betül Esma Kutun