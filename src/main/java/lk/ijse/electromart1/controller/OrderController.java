package lk.ijse.electromart1.controller;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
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
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import lk.ijse.electromart1.db.DBConnection;

import lk.ijse.electromart1.dto.CartTM;
import lk.ijse.electromart1.dto.ItemDTO;
import lk.ijse.electromart1.dto.OrderDTO;
import lk.ijse.electromart1.dto.OrderDetailDTO;
import lk.ijse.electromart1.model.CustomerModel;
import lk.ijse.electromart1.model.ItemModel; 
import lk.ijse.electromart1.model.OrderModel;


public class OrderController implements Initializable {

    @FXML private TextField txtOrderId;
    @FXML private DatePicker dtOrderDate;
    @FXML private ComboBox<String> cmbCusId ;
    

    @FXML private RadioButton rbtnCash;
    @FXML private RadioButton rbtnCard;
    @FXML private RadioButton rbtnOnline;
    @FXML private ToggleGroup paymentToggleGroup;

    @FXML private ComboBox<String> cmbItemCode;
    @FXML private TextField txtItemName;
    @FXML private TextField txtUnitPrice;
    @FXML private TextField txtQty;
  

    @FXML private TableView<CartTM> tblCart;
    @FXML private TableColumn<CartTM, String> colId;
    @FXML private TableColumn<CartTM, String> colItem;
    @FXML private TableColumn<CartTM, Integer> colQty;
    @FXML private TableColumn<CartTM, Double> colTotal;
    

    private final OrderModel orderModel = new OrderModel();
    private final ItemModel itemModel = new ItemModel(); 
    private ObservableList<CartTM> cartList = FXCollections.observableArrayList();
    private final CustomerModel customerModel = new CustomerModel(); 
    @Override
    public void initialize(URL location, ResourceBundle resources) {
      
        paymentToggleGroup = new ToggleGroup();
        rbtnCash.setToggleGroup(paymentToggleGroup);
        rbtnCard.setToggleGroup(paymentToggleGroup);
        rbtnOnline.setToggleGroup(paymentToggleGroup);
        rbtnCash.setSelected(true);

        dtOrderDate.setValue(LocalDate.now());

      
        colId.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
        colItem.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        
        tblCart.setItems(cartList);
        
      
        loadItemCodes();
        loadCustomerIds();
        generateNextOrderId();
    }

    
    private void loadItemCodes() {
        try {
            List<String> itemIds = itemModel.getAllItemIds();
            cmbItemCode.setItems(FXCollections.observableArrayList(itemIds));
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load Item IDs").show();
        }
    }
    private void loadCustomerIds() {
        try {
            List<String> idList = customerModel.getAllCustomerIds();
        ObservableList<String> obList = FXCollections.observableArrayList(idList);
           cmbCusId.setItems(obList);
       } catch (SQLException e) {
        e.printStackTrace();
    }
}
    private void generateNextOrderId() {
    try {
        String nextId = orderModel.getNextOrderId();
        txtOrderId.setText(nextId); 
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

  
    @FXML
    void cmbItemOnAction(ActionEvent event) {
        String code = cmbItemCode.getValue();
        try {
            ItemDTO item = itemModel.searchItem(code);
            if (item != null) {
                txtItemName.setText(item.getName());
                txtUnitPrice.setText(String.valueOf(item.getPrice()));
                txtQty.requestFocus(); 
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnAddToCartOnAction(ActionEvent event) {
        try {
            String code = cmbItemCode.getValue();
            String name = txtItemName.getText();
            int qty = Integer.parseInt(txtQty.getText());
            double unitPrice = Double.parseDouble(txtUnitPrice.getText());
            double total = unitPrice * qty;

            if (code == null || name.isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please select an item!").show();
                return;
            }

            
            CartTM cartItem = new CartTM(code, name, qty, unitPrice, total);

            
            boolean exists = false;
            for (CartTM tm : cartList) {
                if (tm.getItemCode().equals(code)) {
                   
                    tm.setQty(tm.getQty() + qty);
                    tm.setTotal(tm.getTotal() + total);
                    tblCart.refresh();
                    exists = true;
                    break;
                }
            }
            
            if (!exists) {
                cartList.add(cartItem);
            }
            
           
            cmbItemCode.getSelectionModel().clearSelection();
            txtItemName.clear();
            txtUnitPrice.clear();
            txtQty.clear();
            
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Invalid Quantity or Price!").show();
        }
    }

    @FXML
    void btnPlaceOrderOnAction(ActionEvent event) {
        String orderId = txtOrderId.getText();
        LocalDate orderDate = dtOrderDate.getValue();
        
        
        if (cartList.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Cart is empty!").show();
            return;
        }
        if (orderId.isEmpty() || cmbCusId.getValue().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Order ID or Customer ID missing!").show();
            return;
        }

        try {
            int cusId = Integer.parseInt(cmbCusId.getValue()); 

            String paymentMethod = "Cash";
            if (rbtnCard.isSelected()) paymentMethod = "Card";
            else if (rbtnOnline.isSelected()) paymentMethod = "Online";

            List<OrderDetailDTO> orderDetailsList = new ArrayList<>();

            for (CartTM tm : cartList) {
                OrderDetailDTO orderDetail = new OrderDetailDTO(
                    0,
                    tm.getItemCode(),
                    tm.getQty(),
                    tm.getUnitPrice() 
                );
                orderDetailsList.add(orderDetail);
            }

            OrderDTO orderDTO = new OrderDTO(
                orderId,
                orderDate,
                cusId,
                paymentMethod,
                orderDetailsList
            );

            boolean isPlaced = orderModel.placeOrder(orderDTO);

            if (isPlaced) {
                new Alert(Alert.AlertType.INFORMATION, "Order Placed Successfully!").show();
                cartList.clear();
                txtOrderId.clear();
                cmbCusId.getSelectionModel().clearSelection();
            } else {
                new Alert(Alert.AlertType.ERROR, "Order Placement Failed!").show();
            }

        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Customer ID must be a number!").show();
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "SQL Error: " + e.getMessage()).show();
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
    
    @FXML
    private void handlePrint(ActionEvent event) {

        try {
        
            orderModel.printorderReport();
            
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        } 
        
    }
    
}
