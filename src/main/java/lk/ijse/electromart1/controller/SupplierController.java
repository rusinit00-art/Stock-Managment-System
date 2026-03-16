package lk.ijse.electromart1.controller;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import lk.ijse.electromart1.dto.SupplierDTO;
import lk.ijse.electromart1.model.SupplierModel;

public class SupplierController implements Initializable {

    @FXML 
    private TextField txtSupId;
    
    @FXML 
    private TextField txtSupName;
    @FXML 
    private TextField txtCompany;
    @FXML 
    private TextField txtNic;
    @FXML 
    private TextField txtEmail;

    @FXML 
    private TableView<SupplierDTO> tblSupplier;
    @FXML
    private TableColumn<SupplierDTO, String> colId;
    @FXML
    private TableColumn<SupplierDTO, String> colName;
    @FXML 
    private TableColumn<SupplierDTO, String> colCompany;
    @FXML
    private TableColumn<SupplierDTO, String> colNic;
    @FXML
    private TableColumn<SupplierDTO, String> colEmail;

    private final SupplierModel supplierModel = new SupplierModel();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setCellValueFactory();
        loadAllSuppliers();
    }

    private void setCellValueFactory() {
        colId.setCellValueFactory(new PropertyValueFactory<>("supId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("supName"));
        colCompany.setCellValueFactory(new PropertyValueFactory<>("company"));
        colNic.setCellValueFactory(new PropertyValueFactory<>("nic"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
    }

    private void loadAllSuppliers() {
        ObservableList<SupplierDTO> obList = FXCollections.observableArrayList();
        try {
            List<SupplierDTO> dtoList = supplierModel.getAllSuppliers();
            obList.addAll(dtoList);
            tblSupplier.setItems(obList);
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "SQL Error while loading table").show();
        }
    }

    @FXML
    void btnAddOnAction(ActionEvent event) {
        String id = txtSupId.getText();
        String name = txtSupName.getText();
        String company = txtCompany.getText();
        String nic = txtNic.getText();
        String email = txtEmail.getText();

        if (id.isEmpty() || name.isEmpty() || company.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all required fields!").show();
            return;
        }

        SupplierDTO dto = new SupplierDTO(id, name, company, nic, email);

        try {
            boolean isAdded = supplierModel.addSupplier(dto);
            if (isAdded) {
                new Alert(Alert.AlertType.INFORMATION, "Supplier Added Successfully!").show();
                clearFields();
                loadAllSuppliers();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to Add Supplier!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        String id = txtSupId.getText();
        String name = txtSupName.getText();
        String company = txtCompany.getText();
        String nic = txtNic.getText();
        String email = txtEmail.getText();

        SupplierDTO dto = new SupplierDTO(id, name, company, nic, email);

        try {
            boolean isUpdated = supplierModel.updateSupplier(dto);
            if (isUpdated) {
                new Alert(Alert.AlertType.INFORMATION, "Supplier Updated Successfully!").show();
                clearFields();
                loadAllSuppliers();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to Update Supplier!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        String id = txtSupId.getText();

        try {
            boolean isDeleted = supplierModel.deleteSupplier(id);
            if (isDeleted) {
                new Alert(Alert.AlertType.INFORMATION, "Supplier Deleted Successfully!").show();
                clearFields();
                loadAllSuppliers();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to Delete Supplier!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

  
    
    @FXML
    void txtSearchOnAction(ActionEvent event) {
        String id = txtSupId.getText();
        try {
            SupplierDTO dto = supplierModel.searchSupplier(id);
            if (dto != null) {
                txtSupName.setText(dto.getSupName());
                txtCompany.setText(dto.getCompany());
                txtNic.setText(dto.getNic());
                txtEmail.setText(dto.getEmail());
            } else {
                new Alert(Alert.AlertType.WARNING, "Supplier Not Found!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
  
    @FXML
    void onTableClick(MouseEvent event) {
        SupplierDTO selectedItem = tblSupplier.getSelectionModel().getSelectedItem();
        if (selectedItem != null) {
            txtSupId.setText(selectedItem.getSupId());
            txtSupName.setText(selectedItem.getSupName());
            txtCompany.setText(selectedItem.getCompany());
            txtNic.setText(selectedItem.getNic());
            txtEmail.setText(selectedItem.getEmail());
        }
    }

    @FXML
    private void backOnAction(ActionEvent event) {
        try {
            URL resource = getClass().getResource("/lk/ijse/electromart1/Dashboard.fxml");
            if (resource == null) {
                resource = getClass().getResource("/lk/ijse/electromart1/Dashboard.fxml");
            }
            
            if (resource == null) {
                 new Alert(Alert.AlertType.ERROR, "Dashboard Not Found").show();
                 return;
            }

            Parent root = FXMLLoader.load(resource);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Loading Error: " + e.getMessage()).show();
        }
    }

    private void clearFields() {
        txtSupId.clear();
        txtSupName.clear();
        txtCompany.clear();
        txtNic.clear();
        txtEmail.clear();
    }
}
