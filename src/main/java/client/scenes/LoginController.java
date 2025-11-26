package client.scenes;

import database.DatabaseConnection;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class LoginController {

    @FXML
    private Button cancelButton;

    @FXML
    private Button registerButton;

    @FXML
    private Label loginMessageLabel;

    @FXML
    private TextField usernameTextField;

    @FXML
    private PasswordField passwordTextField;

    /**
     * Method that closes screen when pressed
     * @param e action
     */
    public void cancelButtonOnAction(ActionEvent e){
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }

    /**
     * Method that activates when login button is clicked
     * @param e parameter
     */
    public void loginButtonOnAction(ActionEvent e){

        if(usernameTextField.getText().isBlank() == false && passwordTextField.getText().isBlank() == false){
           // loginMessageLabel.setText("You tried to login!");
            validateLogin();
        }
        else{
            loginMessageLabel.setText("Please enter username and password ;)");
        }
    }

    /**
     * Method to hash password using hexadecimal string
     * @param password plaintext password
     * @return hashed password
     */
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashedBytes = md.digest(password.getBytes());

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
     * Method that validates whether the username and password are correct
     */
    public void validateLogin(){
        DatabaseConnection connectNow = new DatabaseConnection();
        Connection connectDB = connectNow.getConnection();

        if (connectDB == null) {
            System.out.println("Connection failed!");
            return;
        }

        String hashedInputPassword = hashPassword(passwordTextField.getText());


        String verifyLogin = "SELECT count(1) FROM gebruiker WHERE Gebruikersnaam = '"
                + usernameTextField.getText() + "' AND Wachtwoord = '"
                + hashedInputPassword + "'";


        try{
            Statement statement = connectDB.createStatement();
            ResultSet queryResult = statement.executeQuery(verifyLogin);

            while(queryResult.next()){


                if(queryResult.getInt(1) == 1){
                    //loginMessageLabel.setText("Welcome!");
                    switchToHomescreen();
                }
                else{
                    loginMessageLabel.setText("Invalid login. Try again.");
                }
            }
        } catch (Exception e) {
             e.printStackTrace();
        }
    }

    /**
     * method that switches to homescreen page
     * @throws IOException exception
     */
    public void switchToHomescreen() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxmls/home.fxml"));
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Method to switch to registration screen
     */
    public void switchToRegistration() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxmls/registration.fxml"));
        Stage stage = (Stage) registerButton.getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
