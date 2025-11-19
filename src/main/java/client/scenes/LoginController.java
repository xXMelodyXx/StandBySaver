package client.scenes;

import database.DatabaseConnection;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class LoginController {

    @FXML
    private Button cancelButton;

    @FXML
    private Label loginMessageLabel;

    @FXML
    private TextField usernameTextField;

    @FXML
    private PasswordField passwordTextField;

    public void cancelButtonOnAction(ActionEvent e){
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }

    public void loginButtonOnAction(ActionEvent e){

        if(usernameTextField.getText().isBlank() == false && passwordTextField.getText().isBlank() == false){
           // loginMessageLabel.setText("You tried to login!");
            validateLogin();
        }
        else{
            loginMessageLabel.setText("Please enter username and password ;)");
        }
    }

    public void validateLogin(){
        DatabaseConnection connectNow = new DatabaseConnection();
        Connection connectDB = connectNow.getConnection();

        if (connectDB == null) {
            System.out.println("Connection failed!");
            return;
        }

        String verifyLogin = "SELECT count(1) FROM users WHERE Username = '"
                + usernameTextField.getText() + "' AND Password = '"
                + passwordTextField.getText() + "'";


        try{
            Statement statement = connectDB.createStatement();
            ResultSet queryResult = statement.executeQuery(verifyLogin);

            while(queryResult.next()){


                if(queryResult.getInt(1) == 1){
                    loginMessageLabel.setText("Welcome!");
                }
                else{
                    loginMessageLabel.setText("Invalid login. Try again.");
                }
            }
        } catch (Exception e) {
             e.printStackTrace();
        }
    }
}
