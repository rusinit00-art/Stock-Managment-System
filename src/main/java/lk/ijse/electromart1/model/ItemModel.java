package lk.ijse.electromart1.model;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import lk.ijse.electromart1.db.DBConnection;
import lk.ijse.electromart1.dto.ItemDTO;
import lk.ijse.electromart1.util.CrudUtil;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

public class ItemModel {
    
  
    public boolean saveItem(ItemDTO itemDTO) throws SQLException {
        return CrudUtil.execute(
                "INSERT INTO ITEM (item_id, name, category, brand, price, qty) VALUES (?, ?, ?, ?, ?, ?)", 
                
                itemDTO.getItemId(),
                itemDTO.getName(),
                itemDTO.getCategory(),
                itemDTO.getBrand(),
                itemDTO.getPrice(),
                itemDTO.getQty()
        );      
    }
    
  
    public boolean updateItem(ItemDTO itemDTO) throws SQLException {
        return CrudUtil.execute(
                "UPDATE ITEM SET name=?, category=?, brand=?, price=?, qty=? WHERE item_id=?", 
                itemDTO.getName(),
                itemDTO.getCategory(),
                itemDTO.getBrand(),
                itemDTO.getPrice(),
                itemDTO.getQty(),
                itemDTO.getItemId()
        );
    }
    
   
    public boolean deleteItem(String id) throws SQLException {
        return CrudUtil.execute("DELETE FROM ITEM WHERE item_id=?", id);
    }
    

    public ItemDTO searchItem(String id) throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM ITEM WHERE item_id=?", id);  
               
        if (rs.next()) {
            return new ItemDTO(
                    rs.getString("item_id"),
                    rs.getString("name"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getString("brand"),
                    rs.getInt("qty")
            );
        }
        return null;
    }
    
   
    public List<ItemDTO> getAllItems() throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM ITEM");
        List<ItemDTO> itemList = new ArrayList<>();
        
        while (rs.next()) {
            itemList.add(new ItemDTO(
                    rs.getString("item_id"),
                    rs.getString("name"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getString("brand"),
                    rs.getInt("qty")
            ));
        }
        return itemList;
    }
    
  
    public List<String> getAllCategories() throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT DISTINCT category FROM ITEM");
        List<String> categoryList = new ArrayList<>();
        while (rs.next()) {
            String cat = rs.getString("category");
            if (cat != null) categoryList.add(cat);
        }
        return categoryList;
    }
    
    public List<String> getAllBrands() throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT DISTINCT brand FROM ITEM");
        List<String> brandList = new ArrayList<>();
        while (rs.next()) {
            String br = rs.getString("brand");
            if (br != null) brandList.add(br);
        }
        return brandList;
    }

    public List<String> getAllItemIds() throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT item_id FROM ITEM");
        List<String> itemIdList = new ArrayList<>();
        while(rs.next()) {
            itemIdList.add(rs.getString("item_id"));
        }
        return itemIdList;
    }


public void printItemReport() throws SQLException, JRException {
        
        Connection conn = DBConnection.getInstance().getConnection();
        
        InputStream inputStream = getClass().getResourceAsStream("/lk/ijse/electromart1/reports/Items_report.jrxml");
        
        JasperReport jr = JasperCompileManager.compileReport(inputStream);
        
        JasperPrint jp = JasperFillManager.fillReport(jr, null, conn); 
    
        JasperViewer.viewReport(jp,false);

    }
}

