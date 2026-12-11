package Algoritmafinal;

/**
 * Giriş bilgilerini koddan değil ortam değişkenlerinden okur:
 * MDC_APP_USER ve MDC_APP_PASSWORD. İkisi de tanımlı değilse giriş yapılamaz.
 */
public class GirisBilgileri {

    public static boolean tanimliMi() {
        return bos(System.getenv("MDC_APP_USER")) == false
            && bos(System.getenv("MDC_APP_PASSWORD")) == false;
    }

    public static boolean dogrula(String kullanici, String sifre) {
        if (!tanimliMi() || kullanici == null || sifre == null) {
            return false;
        }
        return kullanici.equals(System.getenv("MDC_APP_USER"))
            && sifre.equals(System.getenv("MDC_APP_PASSWORD"));
    }

    private static boolean bos(String deger) {
        return deger == null || deger.isEmpty();
    }
}
