package lk.ijse.electromart1.controller;

import java.io.IOException;
import java.net.URL;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.electromart1.dto.ItemDTO;
import lk.ijse.electromart1.model.ItemModel;

import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import lk.ijse.electromart1.util.NavigationUtil;

public class ItemController implements Initializable{

    @FXML
    private TextField txtItemId;

    @FXML
    private TextField txtItemName;

    @FXML
    private ComboBox<String> cmbBrand;

    @FXML
    private ComboBox<String> cmbCategory;

    @FXML
    private TextField txtPrice;

    @FXML
    private TextField txtQty;

    @FXML
    private TableView<ItemDTO> tblItems;

    @FXML
    private TableColumn<ItemDTO, String> colId;

    @FXML
    private TableColumn<ItemDTO, String> colName;

    @FXML
    private TableColumn<ItemDTO, String> colBrand;

    @FXML
    private TableColumn<ItemDTO, String> colCategory;

    @FXML
    private TableColumn<ItemDTO, Double> colPrice;

    @FXML
    private TableColumn<ItemDTO, Integer> colQty;

    private ItemModel itemModel = new ItemModel();

   public void initialize(URL url, ResourceBundle rb) {

        colId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));

        loadComboBoxes();
        loadItemTable();
    }

    private void loadComboBoxes() {

        cmbBrand.setItems(FXCollections.observableArrayList(
                "LG", "Samsung", "Panasonic", "Sharp", "Sony"
        ));

        cmbCategory.setItems(FXCollections.observableArrayList(
                "Kitchen", "Deco", "Home appliances"
        ));
    }

     private void loadItemTable() {
    try {
        List<ItemDTO> list = itemModel.getAllItems();
        ObservableList<ItemDTO> tableList = FXCollections.observableArrayList(list);
        tblItems.setItems(tableList);
    } catch (Exception e) {
        e.printStackTrace();
        new Alert(Alert.AlertType.ERROR, "Failed to load items!").show();
    }
}


    @FXML
    private void btnAddOnAction() {
        try {
            String id = txtItemId.getText();
            String name = txtItemName.getText();
            String category = cmbCategory.getValue();
            double price = Double.parseDouble(txtPrice.getText());
            String brand = cmbBrand.getValue();
            int qty = Integer.parseInt(txtQty.getText());
          
           
            ItemDTO newItem = new ItemDTO(id, name, category, price, brand, qty);

            boolean result = itemModel.saveItem(newItem);

            if (result) {
                new Alert(Alert.AlertType.INFORMATION, "Item Saved Successfully!").show();
                clearFields();
                loadItemTable();
            } else {
                new Alert(Alert.AlertType.ERROR, "Item Save Failed!").show();
            }

        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Price and Qty must be numbers!").show();
        } catch (Exception e) {
            e.printStackTrace(); 
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
        }
    }

    @FXML
    private void btnUpdateOnAction() {
        try {
            String id = txtItemId.getText();
            String name = txtItemName.getText();
            String category = cmbCategory.getValue();
            double price = Double.parseDouble(txtPrice.getText());
            String brand = cmbBrand.getValue();
            int qty = Integer.parseInt(txtQty.getText());

           
            ItemDTO updatedItem = new ItemDTO(id, name, category, price, brand, qty);

            boolean result = itemModel.updateItem(updatedItem);

            if (result) {
                new Alert(Alert.AlertType.INFORMATION, "Item Updated Successfully!").show();
                clearFields();
                loadItemTable();
            } else {
                new Alert(Alert.AlertType.ERROR, "Update Failed!").show();
            }

        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Invalid Input!").show();
        }
    }

      @FXML
private void btnDeleteOnAction() {
    String id = txtItemId.getText();

    if (id.isEmpty()) {
        new Alert(Alert.AlertType.WARNING, "Enter Item ID first!").show();
        return;
    }

    try {
        boolean result = itemModel.deleteItem(id);

        if (result) {
            new Alert(Alert.AlertType.INFORMATION, "Item Deleted!").show();
            clearFields();
            loadItemTable();
        } else {
            new Alert(Alert.AlertType.ERROR, "Delete Failed!").show();
        }
    } catch (Exception e) {
        e.printStackTrace();
        new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
    }
}

  @FXML
    private void btnResetOnAction(ActionEvent event) {
        clearFields();
    }

@FXML
    private void backOnAction(ActionEvent event) {
        try {
            URL resource = getClass().getResource("/lk/ijse/electromart1/Dashboard.fxml");
            
            if (resource == null) {
                resource = getClass().getResource("/lk/ijse/electromart1/Dashboard.fxml");
            }

            if (resource == null) {
                new Alert(Alert.AlertType.ERROR, "Dashboard FXML not found").show();
                return;
            }

            Parent root = FXMLLoader.load(resource);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private void clearFields() {
        txtItemId.clear();
        txtItemName.clear();
        cmbBrand.setValue(null);
        cmbCategory.setValue(null);
        txtPrice.clear();
        txtQty.clear();
    }


@FXML
    private void handlePrint(ActionEvent event) {

        try {
        
            itemModel.printItemReport();
            
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        } 
        
    
    }
}
    


