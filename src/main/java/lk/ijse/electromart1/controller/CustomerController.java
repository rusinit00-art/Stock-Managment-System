package lk.ijse.electromart1.controller;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import lk.ijse.electromart1.db.DBConnection;
import lk.ijse.electromart1.dto.CustomerDTO;
import lk.ijse.electromart1.model.CustomerModel;
import lk.ijse.electromart1.util.NavigationUtil;


public class CustomerController implements Initializable {
    
    
    @FXML
    private TextField idField;
    
    @FXML
    private TextField customerName;
    
    @FXML
    private TextField customerContactnumber;
    
    @FXML
    private TextField customerAddress;
    
    @FXML
    private TextField customerEmail;
    
    @FXML
    private TableView tableCustomer;
    
    @FXML
    private TableColumn colId;
    
    @FXML
    private TableColumn colName;
    
    @FXML
    private TableColumn colAddress;
    
    @FXML
    private TableColumn colEmail;
    
    @FXML
    private TableColumn colContactnumber;
    
    private final String CUSTOMER_ID_REGEX = "^[0-9]+$";
    private final String CUSTOMER_NAME_REGEX = "^[A-Za-z]{3,}$";
    private final String CUSTOMER_ADDRESS_REGEX = "^[A-Za-z0-9]{5,}$";
    private final String CUSTOMER_EMAIL_REGEX = "^[A-Za-z0-9]{15,}$";
    private final String CUSTOMER_CONTACTNUMBER_REGEX = "^[0-9]{10,}(\\.[0-9]?)$";
    
    private final CustomerModel cusModel = new CustomerModel();
    
    
    private final CustomerModel customerModel = new CustomerModel();
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        colId.setCellValueFactory(new PropertyValueFactory<>("cus_id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colContactnumber.setCellValueFactory(new PropertyValueFactory<>("contactnumber"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        
        
        loadCustomerTable();
    }
    
    @FXML
    private void addCustomer() {
        String name = customerName.getText();
        String address = customerAddress.getText();
        String email = customerEmail.getText();
        String contactnumber = customerContactnumber.getText();
        
        try {
            
            CustomerDTO customerDTO = new CustomerDTO(0,name,contactnumber,address, email);
            
            boolean isadded = customerModel.addCustomer(customerDTO);
            

            if(isadded) {
                System.out.println("Customer added successfully!");
                
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Customer added!");
                alert.setHeaderText("Customer added successfully!");
                alert.show();
                
                cleanFields();
                loadCustomerTable(); 
                
            } else {
                System.out.println("Sorry! Something went wrong!");
                
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Customer added!");
                alert.setHeaderText("Sorry! Something went wrong!");
                alert.show();
            }
            
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void SearchCustomer(KeyEvent event) {
    
        if(event.getCode() == KeyCode.ENTER) {
            
            String id = idField.getText();
            
            try {
            
                CustomerDTO customerDTO = customerModel.searchCustomer(id);
                
                if(customerDTO!=null) {
                    customerName.setText(customerDTO.getName());
                    customerAddress.setText(customerDTO.getAddress());
                    customerEmail.setText(customerDTO.getEmail());
                    customerContactnumber.setText(customerDTO.getContactnumber());
                } else {
                    new Alert(Alert.AlertType.ERROR, "Customer not found!").show();
                }
                
            } catch(Exception e) {
                e.printStackTrace();
            }
            
        }
        
    }
    
    @FXML
    private void UpdateCustomer() {
    
        String id = idField.getText();
        String name = customerName.getText();
        String address = customerAddress.getText();
        String email = customerEmail.getText();
        String contactnumber = customerContactnumber.getText();
        
        try {
            
            CustomerDTO cusDTO = new CustomerDTO(Integer.parseInt(id), name,contactnumber,address,email);
            
            boolean isUpdated = customerModel.updateCustomer(cusDTO);

            if(isUpdated) {
                
                new Alert(Alert.AlertType.INFORMATION, "Customer updated successfully!").show();
                
                cleanFields();
                loadCustomerTable();
            } else {
                
                new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
            
            }
            
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        }
        
    }
    
    
    @FXML
    private void DeleteCustomer() {
    
        String id = idField.getText();
        
        try {
       
            boolean isDeleted = customerModel.deleteCustomer(id);

            if(isDeleted) {
                
                new Alert(Alert.AlertType.INFORMATION, "Customer deleted successfully!").show();
                
                cleanFields();
                loadCustomerTable();
            } else {
                
                new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
            
            }
            
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        }
        
    }
    
    
    @FXML
    private void handleCustomerReset() {
    
        cleanFields();
        
    }
    
    
    private void cleanFields() {
    
        idField.setText("");
        customerName.setText("");
        customerContactnumber.setText("");
        customerAddress.setText("");
        customerEmail.setText("");
       
        
    }
    
    
    private void loadCustomerTable() {
        try {
        
            List<CustomerDTO> customerList = customerModel.getAllCustomers();
            
            ObservableList<CustomerDTO> obList = FXCollections.observableArrayList();
            
            for (CustomerDTO customerDTO : customerList) {
                obList.add(customerDTO);
            }
            
            tableCustomer.setItems(obList);
            
        } catch(Exception e) {
            e.printStackTrace();
        }
        
    } 

    
    
   

@FXML
private void backOnAction(ActionEvent event) {
    try {
       
        URL resource = getClass().getResource("/lk/ijse/electromart1/Dashboard.fxml");
        
     
        if (resource == null) {
            
            resource = getClass().getResource("/lk/ijse/electromart1/Dashboard.fxml");
            
            if (resource == null) {
                new Alert(Alert.AlertType.ERROR, "Dashboard.fxml file not found! Check the path.").show();
                return;
            }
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

@FXML
    private void handlePrint(ActionEvent event) {

        try {
        
            customerModel.printCustomerReport();
            
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        } 
        
    }
    
}



     



           
        

   



    




    