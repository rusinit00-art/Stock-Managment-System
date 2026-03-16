package lk.ijse.electromart1.dto;

public class ItemDTO {
    private String itemId;
    private String name;
    private String category;
    private double price;
    private String brand;
    private int qty;

    public ItemDTO(String itemId, String name, String category, double price, String brand,int qty) {
        this.itemId = itemId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.brand = brand;
        this.qty = qty;
    }

    public String getItemId() { 
        return itemId; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public String getCategory() { 
        return category; 
    }
    
    public double getPrice() {
        return price; 
    }
    public String getBrand() {
        return brand; 
    } 
    
    public int getQty() {
        return qty;
    }

    public void setItemId(String itemId) { 
        this.itemId = itemId;
    }
    
    public void setName(String name) { 
        this.name = name; 
    }
    
    public void setCategory(String category) { 
        this.category = category; 
    }
    
    public void setPrice(double price) { 
        this.price = price; 
    }
    
    public void setBrand(String brand) { 
        this.brand = brand; 
    }
    
    public void setQty(int qty) {
        this.qty = qty;
    }
}



