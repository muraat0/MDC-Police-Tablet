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
- 📝 **Rapor Ekleme, Görev Belirleme, Kullanıcı Ekleme:** Konsol menüsünde seçenek olarak bulunur. Bu seçeneklerin verileri kalıcı olarak kaydedip kaydetmediği doğrulanmadı.

---

## 🧱 Kullanılan Teknolojiler

| Katman                | Teknoloji                                                        |
|-----------------------|------------------------------------------------------------------|
| Arayüz                | Java Swing                                                       |
| Veritabanı şeması     | Microsoft SQL Server (`MDC.sql`)                                 |
| Bağlantı kodu         | JDBC (`Database.java`); şu an arayüz ekranları tarafından kullanılmıyor |

---

## 🖥️ Ekran Görüntüleri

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
