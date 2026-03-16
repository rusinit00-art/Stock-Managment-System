package lk.ijse.electromart1.dto;

public class OrderDetailDTO {
    private int orderId;
    private String itemCode;
    private int qty;
    private double unitPrice;

    public OrderDetailDTO(int orderId,String itemCode, int qty, double unitPrice) {
        this.orderId = orderId;
        this.itemCode = itemCode;
        this.qty = qty;
        this.unitPrice = unitPrice;
    }
    public int getorderId() { return orderId; }
    public String getItemCode() { return itemCode; }
    public int getQty() { return qty; }
    public double getUnitPrice() { return unitPrice; }
}
