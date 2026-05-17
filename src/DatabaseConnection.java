import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:postgresql://localhost:5434/hastane_db";

    private static final String USER = "postgres";

    private static final String PASSWORD = "SIFREN";

    public static Connection getConnection() {

        try {

            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Bağlantı başarılı!");

            return conn;

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}