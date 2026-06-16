package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * JDBC Connection Class
 * 
 * TUSHUNCHASI:
 * Java dasturini PostgreSQL ma'lumotlar bazasi bilan bog'lash.
 * 
 * VAZIFASI:
 * - Databasega ulanish (Connection yaratish)
 * - Ulanishni yopish
 * - Singleton pattern orqali bitta ulanishdan foydalanish
 */
public class DatabaseConnection {

    // ===== DATABASE KONFIGURATSIYASI =====
    private static final String URL = "jdbc:postgresql://localhost:5432/student_db";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "your_password"; // O'z parolingizni yozing

    // Singleton instance
    private static Connection connection = null;

    // ===== ULANISH YARATISH =====
    public static Connection getConnection() {
        if (connection == null) {
            try {
                // 1. PostgreSQL driverini yuklash
                Class.forName("org.postgresql.Driver");

                // 2. Ulanishni yaratish
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);

                System.out.println("✅ PostgreSQL ga muvaffaqiyatli ulandi!");

            } catch (ClassNotFoundException e) {
                System.out.println("❌ PostgreSQL Driver topilmadi!");
                System.out.println("   postgresql-xx.x.x.jar faylini classpath ga qo'shing.");
                e.printStackTrace();
            } catch (SQLException e) {
                System.out.println("❌ Database ga ulanishda xatolik!");
                System.out.println("   URL, username yoki password ni tekshiring.");
                e.printStackTrace();
            }
        }
        return connection;
    }

    // ===== ULANISHNI YOPISH =====
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("✅ Database ulanishi yopildi.");
            } catch (SQLException e) {
                System.out.println("❌ Ulanishni yopishda xatolik!");
                e.printStackTrace();
            }
        }
    }
}
