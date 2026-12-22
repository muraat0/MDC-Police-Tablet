# 🚓 Polis Tableti (MDC)

## 📌 Proje Hakkında

**Polis Tableti (MDC - Mobile Data Computer)**, polis ekiplerinin plaka ve kişi sorgulama, rapor ekleme, görev belirleme ve kullanıcı ekleme işlemlerinin arayüzünü denemek için hazırlanmış bir **Java Swing masaüstü prototipidir**.

> ⚠️ Bu bir prototiptir. Sorgu ekranları veritabanına bağlanmaz; sabit örnek verilerle çalışır. Gerçek kullanım için tasarlanmamıştır.

- 🎓 **Proje Sahibi:** Murat
- 🛠️ **Teknolojiler:** Java (IntelliJ)

---

## 🎯 Prototipteki Özellikler

- 🔍 **Plaka Sorgulama:** Örnek plakalardan birini (`34ABC123`, `06XYZ789`) girdiğinizde sabit örnek kaydı gösterir.
- 👤 **Kişi Sorgulama:** Örnek TC kimlik numaralarından birini (`12345678901`, `98765432109`) girdiğinizde sabit örnek kaydı gösterir.
- 📝 **Rapor Ekleme, Görev Belirleme, Kullanıcı Ekleme:** Konsol menüsünde ve Swing arayüzünde form olarak bulunur. Girilen bilgiler kalıcı olarak kaydedilmez; program kapanınca silinir.

---

## 🧱 Kullanılan Teknolojiler

| Katman                | Teknoloji                                                        |
|-----------------------|------------------------------------------------------------------|
| Arayüz                | Java Swing                                                       |
| Veritabanı şeması     | Microsoft SQL Server (`MDC.sql`)                                 |
| Bağlantı kodu         | JDBC (`Database.java`); şu an arayüz ekranları tarafından kullanılmıyor |

---

## 🖥️ Ekran Görüntüleri

| Giriş ekranı | Ana panel |
|---|---|
| <img src="Giri%C5%9F.png" alt="Giriş ekranı" width="320"> | <img src="Panel.png" alt="Ana panel" width="480"> |

Diğer ekranlar:

- https://prnt.sc/3SMlMRiKPqqK > Login
- https://prnt.sc/0kvnLIOIh9Ah > Sorgu 1
- https://prnt.sc/JCF29IcsM2nc > Sorgu 2
- https://prnt.sc/UUTRNyFhMoj8 > Plaka sorgu
- https://prnt.sc/DcIiUG3cZJI5 > Rapor ekleme
- https://prnt.sc/wRzeXaWNJjwu > Görev belirleme
- https://prnt.sc/JZfN8tRkq0Ng > Kullanıcı ekleme

---

## ⚙️ Kurulum ve Çalıştırma

1. Bu repoyu klonlayın:
   ```bash
   git clone https://github.com/muraat0/MDC-Police-Tablet.git
   cd MDC-Police-Tablet
   ```

2. Giriş bilgilerini ortam değişkeni olarak tanımlayın. Kullanıcı adı ve şifre artık kodda yazılı değildir; tanımlanmazsa giriş yapılamaz. Değişkenlerin listesi `.env.example` dosyasındadır.

   PowerShell (Windows):
   ```powershell
   $env:MDC_APP_USER = "kullanici-adiniz"
   $env:MDC_APP_PASSWORD = "sifreniz"
   ```

   Bash (Linux / macOS):
   ```bash
   export MDC_APP_USER="kullanici-adiniz"
   export MDC_APP_PASSWORD="sifreniz"
   ```

   IntelliJ IDEA kullanıyorsanız aynı değişkenleri **Run > Edit Configurations > Environment variables** alanına girebilirsiniz.

3. Derleyin (JDK 8 veya üzeri):
   ```bash
   javac -encoding UTF-8 -d out *.java
   ```

4. Çalıştırın:
   ```bash
   # Swing arayüzü
   java -cp out Algoritmafinal.mdcGUI

   # Konsol sürümü
   java -cp out Algoritmafinal.mdc
   ```

---

## 🔐 Ortam Değişkenleri

| Değişken | Nerede kullanılır |
|---|---|
| `MDC_APP_USER`, `MDC_APP_PASSWORD` | Konsol ve Swing arayüzündeki giriş kontrolü (`GirisBilgileri.java`) |
| `MDC_DB_USER`, `MDC_DB_PASSWORD` | SQL Server bağlantısı (`Database.java`) |

`MDC.sql` içindeki örnek kullanıcının şifresi `DEGISTIR_BENI` olarak bırakılmıştır; şemayı kurarken kendi değerinizle değiştirin. Gerçek şifreleri koda, SQL dosyasına veya `.env` dosyasına yazıp depoya göndermeyin (`.env` dosyası `.gitignore` ile dışarıda tutulur).
