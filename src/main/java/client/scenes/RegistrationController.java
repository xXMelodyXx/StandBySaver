package client.scenes;

import database.DatabaseConnection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Statement;
import java.security.MessageDigest;

public class RegistrationController {

    @FXML
    private TextField usernameField;

    @FXML
    private TextField vnTextField;

    @FXML
    private TextField anTextField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private Label messageLabel;

    @FXML
    private Button backButton;

    /**
     * Simple password hashing method - same as in LoginController
     */
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashedBytes = md.digest(password.getBytes());

            // Convert to hexadecimal string
            StringBuilder sb = new StringBuilder();
            for (byte b : hashedBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        } catch (Exception e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }

    /**
     * Method called when register button is clicked
     */
    public void registerButtonOnAction() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String confirmedPassword = confirmPasswordField.getText();
        String voornaam = vnTextField.getText();
        String achternaam = anTextField.getText();

        // Check empty fields
        if (username.isBlank() || password.isBlank() || confirmedPassword.isBlank()) {
            messageLabel.setText("Vul alle verplichte velden in");
            return;
        }

        // Check if passwords match
        if (!password.equals(confirmedPassword)) {
            messageLabel.setText("Wachtwoorden komen niet overeen!");
            return;
        }

        // Hash the password before storing
        String hashedPassword = hashPassword(password);

        DatabaseConnection connectNow = new DatabaseConnection();
        Connection connectDB = connectNow.getConnection();

        if (connectDB == null) {
            messageLabel.setText("Database connection failed!");
            return;
        }

        String registerQuery = "INSERT INTO gebruiker (Gebruikersnaam, Wachtwoord, Voornaam, Achternaam) VALUES ('"
                + username + "', '" + hashedPassword + "', '" + voornaam + "', '" + achternaam + "')";

        try {
            Statement statement = connectDB.createStatement();
            int rowsAffected = statement.executeUpdate(registerQuery);

            if (rowsAffected > 0) {
                messageLabel.setText("User registered successfully!");
            } else {
                messageLabel.setText("Registration failed!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            messageLabel.setText("Username already exists!");
        }
    }

    /**
     * Method to go back to login screen
     */
    public void backToLogin() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxmls/loginScreen.fxml"));
        Stage stage = (Stage) backButton.getScene().getWindow(); // Assuming you have a backButton field
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}