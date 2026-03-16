package lk.ijse.electromart1.dto;

public class SupplierDTO {
    private String supId;
    private String sup_name;
    private String company;
    private String nic;
    private String email;
 

    public SupplierDTO(String supId, String sup_name, String company, String nic, String email) {
        this.supId = supId;
        this.sup_name = sup_name;
        this.company = company;
        this.nic = nic;
        this.email = email;
    }

    public String getSupId() { return supId; }
    public String getSupName() { return sup_name; }
    public String getCompany() { return company; }
    public String getNic() { return nic; }
    public String getEmail() { return email; }

    public void setSupId(String supId) { this.supId = supId; }
    public void setSupName(String name) { this.sup_name = sup_name; }
    public void setCompany(String company) { this.company = company; }
    public void setNic(String nic) { this.nic = nic; }
    public void setEmail(String email) { this.email = email; }
}
