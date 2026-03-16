package lk.ijse.electromart1.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrderDTO {
    private String orderId;
    private LocalDate orderDate;
    private int cusId;
    private String paymentMethod;
    
    private List<OrderDetailDTO> orderDetailsList = new ArrayList<>(); 

    public OrderDTO() {
    }

    public OrderDTO(String orderId, LocalDate orderDate, int cusId, String paymentMethod, List<OrderDetailDTO> orderDetailsList) {
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.cusId = cusId;
        this.paymentMethod = paymentMethod;
        this.orderDetailsList = orderDetailsList;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }

    public int getCusId() { return cusId; }
    public void setCusId(int cusId) { this.cusId = cusId; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

   
    public List<OrderDetailDTO> getOrderDetailsList() { return orderDetailsList; }
    public void setOrderDetailsList(List<OrderDetailDTO> orderDetailsList) { this.orderDetailsList = orderDetailsList; }
}