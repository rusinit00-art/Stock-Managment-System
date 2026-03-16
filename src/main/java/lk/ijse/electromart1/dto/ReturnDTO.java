package lk.ijse.electromart1.dto;

import java.time.LocalDate;

public class ReturnDTO {
    private int returnId;      
    private String returnItem; 
    private int orderId;      
    private int itemId;       
    private String reason;
    private LocalDate returnDate;
    private int qty;

    public ReturnDTO(int returnId, String returnItem, int orderId, int itemId, String reason, LocalDate returnDate, int qty) {
        this.returnId = returnId;
        this.returnItem = returnItem;
        this.orderId = orderId;
        this.itemId = itemId;
        this.reason = reason;
        this.returnDate = returnDate;
        this.qty = qty;
    }

   
    public int getReturnId() { return returnId; }
    public String getReturnItem() { return returnItem; }
    public int getOrderId() { return orderId; }
    public int getItemId() { return itemId; }
    public String getReason() { return reason; }
    public LocalDate getReturnDate() { return returnDate; }
    public int getQty() { return qty; }
}