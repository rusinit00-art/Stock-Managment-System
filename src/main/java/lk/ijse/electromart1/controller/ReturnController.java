package lk.ijse.electromart1.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import lk.ijse.electromart1.dto.ReturnDTO;
import lk.ijse.electromart1.dto.ReturnTM;
import lk.ijse.electromart1.model.ReturnModel;
import lk.ijse.electromart1.model.ItemModel; 

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;
import lk.ijse.electromart1.model.OrderModel;

public class ReturnController implements Initializable {

   
    @FXML private ComboBox<String> cmbOrderId;
    @FXML private DatePicker dtDate;
    @FXML private ComboBox<String> cmbItemId; 
    @FXML private ComboBox<String> cmbReason; 
    @FXML private TextField txtQty;
    @FXML private Label lblTotal;

    @FXML private TableView<ReturnTM> tblReturns;
    @FXML private TableColumn<ReturnTM, String> colItemId; 
    @FXML private TableColumn<ReturnTM, String> colItemName;
    @FXML private TableColumn<ReturnTM, Integer> colQty;
    @FXML private TableColumn<ReturnTM, Double> colUnitPrice;
    @FXML private TableColumn<ReturnTM, Double> colRefundAmount;

   
    private final ReturnModel returnModel = new ReturnModel();
    private final ItemModel itemModel = new ItemModel(); 
    private ObservableList<ReturnTM> tmList = FXCollections.observableArrayList();
    private final OrderModel orderModel = new OrderModel();
    private double netTotal = 0.0;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setCellValueFactory();
        loadReasons();
        loadItemIds(); 
        loadOrderIds();
        dtDate.setValue(LocalDate.now()); 
    }

    private void setCellValueFactory() {
        colItemId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colRefundAmount.setCellValueFactory(new PropertyValueFactory<>("totalRefund"));
        
        tblReturns.setItems(tmList);
    }

    private void loadReasons() {
        ObservableList<String> reasons = FXCollections.observableArrayList(
            "Damaged","Short","Wrong Item", "Not Working", "Other"
        );
        cmbReason.setItems(reasons);
    }

    private void loadItemIds() {
        try {
         
            List<String> ids = itemModel.getAllItemIds();
            cmbItemId.setItems(FXCollections.observableArrayList(ids));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void loadOrderIds() {
    try {
        List<String> ids = orderModel.getAllOrderIds();
        cmbOrderId.setItems(FXCollections.observableArrayList(ids));
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    
    @FXML
    void btnSearchOnAction(ActionEvent event) {
        String orderId = cmbOrderId.getValue();
        if (orderId.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter Order ID!").show();
            return;
        }
        
        System.out.println("Searching Order: " + orderId);
        new Alert(Alert.AlertType.INFORMATION, "Order Found! Select Item ID.").show();
    }

   
    @FXML
    void btnAddToListOnAction(ActionEvent event) {
        try {
            String itemId = cmbItemId.getValue();
            String qtyText = txtQty.getText();
            String reason = cmbReason.getValue();

            
            if (itemId == null || qtyText.isEmpty() || reason == null) {
                new Alert(Alert.AlertType.WARNING, "Please select Item, Reason and enter Qty!").show();
                return;
            }

            int qty = Integer.parseInt(qtyText);

           
            var itemData = returnModel.getItemDetails(Integer.parseInt(itemId)); 

            if (itemData != null) {
                String name = itemData.getReturnItem(); 
                double unitPrice = itemData.getQty();   
                double total = unitPrice * qty;

                ReturnTM tm = new ReturnTM(Integer.parseInt(itemId), name, qty, unitPrice, total);
                tmList.add(tm);

                calculateTotal(); 
                txtQty.clear();
                cmbItemId.setValue(null);
            }

        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Qty must be a number!").show();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

   
    @FXML
    void btnReturnOnAction(ActionEvent event) {
        if (tmList.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "No items to return!").show();
            return;
        }
        
        if (cmbOrderId.getValue() == null || cmbOrderId.getValue().isEmpty()) { 
             new Alert(Alert.AlertType.WARNING, "Order ID is missing!").show();
             return;
        }

        try {
            int orderId = Integer.parseInt(cmbOrderId.getValue()); 
            String reason = cmbReason.getValue(); 
            LocalDate date = dtDate.getValue();
            boolean isSuccess = true;

           
            for (ReturnTM tm : tmList) {
                ReturnDTO dto = new ReturnDTO(
                    0, 
                    tm.getItemName(),
                    orderId,
                    tm.getItemId(),
                    reason, 
                    date,
                    tm.getQty()
                );

                boolean result = returnModel.placeReturn(dto);
                if (!result) {
                    isSuccess = false;
                    break;
                }
            }

            if (isSuccess) {
                new Alert(Alert.AlertType.INFORMATION, "Return Processed Successfully!").show();
                btnClearOnAction(event); 
            } else {
                new Alert(Alert.AlertType.ERROR, "Process Failed!").show();
            }

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
        }
    }

   
    @FXML
    void btnClearOnAction(ActionEvent event) {
        cmbOrderId.getSelectionModel().clearSelection();
        cmbItemId.setValue(null);
        cmbReason.setValue(null);
        txtQty.clear();
        dtDate.setValue(LocalDate.now());
        tmList.clear();
        netTotal = 0.0;
    }

    @FXML
    void btnCancelOnAction(ActionEvent event) {
        btnClearOnAction(event); 
    }

   
    @FXML
    void btnBackOnAction(ActionEvent event) {
        try {
            URL resource = getClass().getResource("/lk/ijse/electromart1/Dashboard.fxml");
            if (resource == null) resource = getClass().getResource("/lk/ijse/electromart1/Dashboard.fxml");
            
            Parent root = FXMLLoader.load(resource);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

   
    private void calculateTotal() {
        netTotal = 0;
        for (ReturnTM tm : tmList) {
            netTotal += tm.getTotalRefund();
        }
        lblTotal.setText("Total Refund: " + netTotal);
    }
}
