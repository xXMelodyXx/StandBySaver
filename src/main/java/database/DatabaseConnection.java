package database;
import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public Connection getConnection() {

        String databaseName = DatabaseConfig.DB_NAME;
        String databaseUser = DatabaseConfig.DB_USER;
        String databasePassword = DatabaseConfig.DB_PASSWORD;

        String url = "jdbc:mysql://localhost:3306/" + databaseName;

        try {
            return DriverManager.getConnection(url, databaseUser, databasePassword);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
