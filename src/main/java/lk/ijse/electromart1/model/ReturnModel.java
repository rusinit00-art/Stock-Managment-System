package lk.ijse.electromart1.model;

import lk.ijse.electromart1.db.DBConnection;
import lk.ijse.electromart1.dto.ReturnDTO;
import lk.ijse.electromart1.util.CrudUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReturnModel {


public boolean placeReturn(ReturnDTO returnDTO) throws SQLException {
    Connection connection = null;
    try {
        
        connection = DBConnection.getInstance().getConnection();
        // trans.start
        connection.setAutoCommit(false); 

       
        boolean isReturnSaved = CrudUtil.execute(
            "INSERT INTO RETURN_TABLE (return_item, order_id, item_id, reason, return_date, qty) VALUES (?, ?, ?, ?, ?, ?)",
            returnDTO.getReturnItem(),
            returnDTO.getOrderId(),
            returnDTO.getItemId(),
            returnDTO.getReason(),
            returnDTO.getReturnDate(),
            returnDTO.getQty()
        );
           
        if (isReturnSaved) {
          
            boolean isStockUpdated = CrudUtil.execute(
                "UPDATE ITEM SET qty = qty + ? WHERE item_id = ?",
                returnDTO.getQty(),
                returnDTO.getItemId()
            );
             
            if (isStockUpdated) {
                // finish
                connection.commit(); 
                return true;
            }
        }
       
        connection.rollback();
        return false;

    } catch (SQLException e) {
     
        if (connection != null) connection.rollback();
        throw e;
     
    } finally {
        if (connection != null) connection.setAutoCommit(true);
    }
} 


public ReturnDTO getItemDetails(int itemId) throws SQLException {
    ResultSet rs = CrudUtil.execute("SELECT name, price FROM ITEM WHERE item_id = ?", itemId);
    if (rs.next()) {
        
        return new ReturnDTO(0, rs.getString("name"), 0, itemId, "", null, (int) rs.getDouble("price"));
    }
    return null;
}
}

