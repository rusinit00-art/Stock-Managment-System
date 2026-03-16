package lk.ijse.electromart1.dto;

public class CustomerDTO {
    private int cus_id;
    private String name;
    private String contact_number;
    private String address;
    private String email;
    

     public CustomerDTO(int cus_id, String cus_name,String contact_number, String address, String email) {
        this.cus_id = cus_id;
        this.name = cus_name;
        this.contact_number = contact_number;
         this.address = address;
        this.email = email;
        
    }

    public int getCus_id() { 
        return cus_id;
    }
    
    public String getName() { 
        return name;
    }
    
    
    public String getContactnumber() {
        return contact_number;
    }
     public String getAddress() { 
        return address;
    }
    public String getEmail() { 
        return email; 
    }

    public void setCusid(int cus_id) { 
        this.cus_id = cus_id; 
    }
    
    public void setName(String name) { 
        this.name = name; 
    }
    
    public void setContactNumber(String contact_number) { 
        this.contact_number = contact_number;
    }
    
    public void setAddress(String address) { 
        this.address = address; 
    }
    
    public void setEmail(String email) { 
        this.email = email; 
    }
}
