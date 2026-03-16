package lk.ijse.electromart1.controller;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import lk.ijse.electromart1.App;

public class LoginController {

    @FXML
    private TextField usernameField;
    
    @FXML
    private PasswordField passwordField;
    
    @FXML
    private void login() throws IOException {
        String realUsername = "rt";
        String realPassword = "123";
      
        String username = usernameField.getText();
        String password = passwordField.getText();
       
        
        System.out.println(username + " - " + password);
        
        if(username.equals(realUsername) & password.equals(realPassword)) {
            System.out.println("Dashboard");
            App.setRoot("Dashboard");
            
        } else {
           
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Login Failed");
            alert.setHeaderText(null);
            alert.setContentText("Invalid username or password!");
            alert.showAndWait();

            
            usernameField.clear();
            passwordField.clear();
            usernameField.requestFocus();
        }
    }
    
}