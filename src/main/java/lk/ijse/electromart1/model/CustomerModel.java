package lk.ijse.electromart1.model;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import lk.ijse.electromart1.db.DBConnection;
import lk.ijse.electromart1.dto.CustomerDTO;
import lk.ijse.electromart1.util.CrudUtil;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;



public class CustomerModel {

    public boolean addCustomer(CustomerDTO customerDTO) throws SQLException {
        
        boolean result = CrudUtil.execute("INSERT INTO CUSTOMER (cus_name,contact_number, address, email) VALUES (?,?,?,?)", customerDTO.getName(),customerDTO.getContactnumber(), customerDTO.getAddress(), customerDTO.getEmail() );
        return result;
    }
    
    public CustomerDTO searchCustomer(String id) throws SQLException {
    
        
        ResultSet rs = CrudUtil.execute("SELECT * FROM CUSTOMER WHERE id=?", Integer.parseInt(id));
        
        CustomerDTO customerDTO = null;
        
        if(rs.next()) {
            int cusId = rs.getInt("cus_id");
            String cusName = rs.getString("cus_name");
            String Contactnumber = rs.getString("contact_number");
            String Address = rs.getString("address");
            String Email = rs.getString("email");
            

            customerDTO = new CustomerDTO(cusId, cusName,Contactnumber, Address, Email);
        }
        
        return customerDTO;
        
    }
    
    public boolean updateCustomer(CustomerDTO customerDTO) throws SQLException  {
   
            boolean result = CrudUtil.execute("UPDATE CUSTOMER SET cus_name=?,contact_number=?, address=?, email=? WHERE cus_id=?",customerDTO.getName(),customerDTO.getContactnumber(),customerDTO.getAddress(), customerDTO.getEmail(),customerDTO.getCus_id());
            return result;
    }
    
    public boolean deleteCustomer(String cus_id) throws SQLException {
    
            boolean result = CrudUtil.execute("DELETE FROM CUSTOMER WHERE cus_id=?", cus_id);
            return result;
            
    }
    
    public List<CustomerDTO> getAllCustomers() throws SQLException {
        
        ResultSet rs = CrudUtil.execute("SELECT * FROM CUSTOMER");
        
        List<CustomerDTO> customerList = new ArrayList<>();
        
        while(rs.next()) {
            int cus_id = rs.getInt("cus_id");
            String cus_name = rs.getString("cus_name");
             String contact_number = rs.getString("contact_number");
            String address = rs.getString("address");
            String email = rs.getString("email");
           

            
            CustomerDTO customerDTO = new CustomerDTO(cus_id, cus_name,contact_number, address, email);
            customerList.add(customerDTO);
        }
        
        return customerList;
    }
    
    
    public List<String> getAllCustomerIds() throws SQLException {
      ResultSet rs = CrudUtil.execute("SELECT cus_id FROM CUSTOMER");
      List<String> idList = new ArrayList<>();
    while (rs.next()) {
        idList.add(rs.getString(1));
    }
    return idList;
}


    public void printCustomerReport() throws SQLException, JRException {
        
        Connection conn = DBConnection.getInstance().getConnection();
        
        InputStream inputStream = getClass().getResourceAsStream("/lk/ijse/electromart1/reports/emcustomer_report.jrxml");
        
        JasperReport jr = JasperCompileManager.compileReport(inputStream);
        
        JasperPrint jp = JasperFillManager.fillReport(jr, null, conn); 
    
        JasperViewer.viewReport(jp,false);

    }
}



    