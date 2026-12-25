import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class Conn {
    Connection connection;
    Statement statement;

    public Conn() {
        try {
            String dbPassword = System.getenv("HOTEL_DB_PASSWORD");

            if (dbPassword == null || dbPassword.isEmpty()) {
                throw new SQLException("HOTEL_DB_PASSWORD is not configured.");
            }

            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hotelMS",
                    "root",
                    dbPassword
            );

            statement = connection.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}