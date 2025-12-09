package client;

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
        //primaryStage.setTitle("Date Picker App");
        primaryStage.setScene(new Scene(root, 600, 400));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
