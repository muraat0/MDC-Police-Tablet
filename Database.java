package Algoritmafinal;
import java.sql.Connection;
import java.sql.DriverManager;

public class Database {
    public static Connection baglan() {
        try {
            // "localhost" senin bilgisayarın, "1433" SQL portu
            // Kullanıcı adı ve şifre ortam değişkenlerinden okunur: MDC_DB_USER, MDC_DB_PASSWORD
            String url = "jdbc:sqlserver://localhost:1433;databaseName=PoliceMDC;encrypt=true;trustServerCertificate=true;";
            return DriverManager.getConnection(url, System.getenv("MDC_DB_USER"), System.getenv("MDC_DB_PASSWORD"));
        } catch (Exception e) {
            System.out.println("Bağlantı Hatası: " + e.getMessage());
            return null;
        }
    }
}