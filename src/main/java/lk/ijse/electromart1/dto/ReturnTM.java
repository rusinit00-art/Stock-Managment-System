package lk.ijse.electromart1.dto;

public class ReturnTM {
    private int itemId;
    private String itemName;
    private int qty;
    private double unitPrice;
    private double totalRefund;

    public ReturnTM(int itemId, String itemName, int qty, double unitPrice, double totalRefund) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.qty = qty;
        this.unitPrice = unitPrice;
        this.totalRefund = totalRefund;
    }

    public int getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public int getQty() { return qty; }
    public double getUnitPrice() { return unitPrice; }
    public double getTotalRefund() { return totalRefund; }
}