package lk.ijse.electromart1.dto;

public class CartTM {
    private String itemCode;
    private String itemName;
    private int qty;
    private double unitPrice;
    private double total;

    public CartTM() {
    }

 
   public CartTM(String itemCode, String itemName, int qty, double unitPrice) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.qty = qty;
        this.unitPrice = unitPrice;
        this.total = qty * unitPrice; 
    }

   public CartTM(String itemCode, String itemName, int qty, double unitPrice, double total) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.qty = qty;
        this.unitPrice = unitPrice;
        this.total = total;
        
    }

    public String getItemCode() {
        return itemCode;
    }
    public void setItemCode(String itemCode) { this.itemCode = itemCode; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    @Override
    public String toString() {
        return "CartTM{" + "itemCode='" + itemCode + '\'' + ", itemName='" + itemName + '\'' + ", qty=" + qty + ", unitPrice=" + unitPrice + ", total=" + total + '}';
    }
    
}