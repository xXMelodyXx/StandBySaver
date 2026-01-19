package client;

import database.DatabaseConfig;
import database.DatabaseConnection;
import java.sql.Connection;
import java.util.Scanner;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.net.URL;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        System.out.println("Working Directory: " + System.getProperty("user.dir"));

        // Load FXML
        URL fxmlUrl = getClass().getResource("/fxmls/loginScreen.fxml");
        System.out.println("FXML URL: " + fxmlUrl);

        if (fxmlUrl == null) {
            System.out.println("FXML not found!");
            return;
        }

        Parent root = FXMLLoader.load(fxmlUrl);
        //primaryStage.initStyle(StageStyle.UNDECORATED);
        primaryStage.setScene(new Scene(root, 600, 400));
        primaryStage.show();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Database naam: ");
        DatabaseConfig.DB_NAME = scanner.nextLine();

        System.out.print("Database gebruiker: ");
        DatabaseConfig.DB_USER = scanner.nextLine();

        System.out.print("Database wachtwoord: ");
        DatabaseConfig.DB_PASSWORD = scanner.nextLine();

        DatabaseConnection db = new DatabaseConnection();
        Connection conn = db.getConnection();

        if (conn != null) {
            System.out.println("Database connectie gelukt!");
            try { conn.close(); } catch (Exception ignored) {}
            launch(args);
        } else {
            System.out.println("Database connectie mislukt. Applicatie stopt.");
            System.exit(1);
        }
    }

}
