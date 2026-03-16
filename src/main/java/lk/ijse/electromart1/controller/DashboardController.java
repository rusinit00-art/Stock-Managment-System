package lk.ijse.electromart1.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class DashboardController {

    @FXML private Button btnCustomer;
    @FXML private Button btnOrder;
    @FXML private Button btnItem;
    @FXML private Button btnSupplier;
    @FXML private Button btnReturn;
    @FXML private Button btnEmployee;

  
    private void loadScene(String fxmlFile, ActionEvent event) {
        try {
           
            String path = "/lk/ijse/electromart1/" + fxmlFile + ".fxml";
            URL resource = getClass().getResource(path);

            if (resource == null) {
                path = "/lk/ijse/electromart1/" + fxmlFile + ".fxml";
                resource = getClass().getResource(path);
            }

            if (resource == null) {
                new Alert(Alert.AlertType.ERROR, "File Not Found: " + fxmlFile + ".fxml").show();
                return;
            }

            Parent root = FXMLLoader.load(resource);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Manage " + fxmlFile);
            stage.centerOnScreen();
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "UI Loading Error: " + e.getMessage()).show();
        }
    }

    @FXML
    private void openCustomer(ActionEvent event) {
        loadScene("Customer", event);
    }

    @FXML
    private void openOrder(ActionEvent event) {
        loadScene("Order", event);
    }

    @FXML
    private void openItem(ActionEvent event) {
        loadScene("Item", event);
    }

    @FXML
    private void openSupplier(ActionEvent event) {
        loadScene("Supplier", event);
    }

    @FXML
    private void openReturn(ActionEvent event) {
        loadScene("Return", event);
    }

    @FXML
    private void openEmployee(ActionEvent event) {
        loadScene("Employee", event);
    }
}