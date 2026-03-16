package lk.ijse.electromart1.model;

import java.io.InputStream;
import lk.ijse.electromart1.db.DBConnection;
import lk.ijse.electromart1.dto.OrderDTO;
import lk.ijse.electromart1.dto.OrderDetailDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import lk.ijse.electromart1.util.CrudUtil;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

public class OrderModel {

    
    public boolean placeOrder(OrderDTO orderDTO) throws SQLException {
        Connection connection = null;
        try {
            connection = DBConnection.getInstance().getConnection();
            // trans.start
            connection.setAutoCommit(false); 

            
            boolean isOrderSaved = saveOrder(orderDTO, connection);

            if (isOrderSaved) {
                
                boolean isDetailsSaved = saveOrderDetails(orderDTO, connection);

                if (isDetailsSaved) {
                    // finish
                    connection.commit(); 
                    return true;
                }
            }
            
            connection.rollback();
            return false;

        } catch (SQLException e) {
            if (connection != null) connection.rollback();
            e.printStackTrace();
            return false;
        } finally {
            if (connection != null) connection.setAutoCommit(true);
        }
    }
    
    public String getNextOrderId() throws SQLException {
    ResultSet rs = CrudUtil.execute("SELECT order_id FROM orders ORDER BY order_id DESC LIMIT 1");
    if (rs.next()) {
        int lastId = rs.getInt(1);
        return String.valueOf(lastId + 1);
    }
    return "1"; 
}
    
    
public List<String> getAllOrderIds() throws SQLException {
    ResultSet rs = CrudUtil.execute("SELECT order_id FROM ORDERS");
    List<String> orderIds = new ArrayList<>();
    while (rs.next()) {
        orderIds.add(rs.getString(1));
    }
    return orderIds;
}

   
    private boolean saveOrder(OrderDTO orderDTO, Connection connection) throws SQLException {
        String sql = "INSERT INTO ORDERS (order_id, order_date, cus_id, payment_method) VALUES (?, ?, ?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql);
        
        pstm.setString(1, orderDTO.getOrderId()); 
        pstm.setDate(2, java.sql.Date.valueOf(orderDTO.getOrderDate()));
        pstm.setInt(3, orderDTO.getCusId());      
        pstm.setString(4, orderDTO.getPaymentMethod());

        return pstm.executeUpdate() > 0;
    }

    
    private boolean saveOrderDetails(OrderDTO orderDTO, Connection connection) throws SQLException {
        for (OrderDetailDTO detail : orderDTO.getOrderDetailsList()) {
            
          
            String sqlDetail = "INSERT INTO ORDER_DETAILS (order_id, item_id, qty, unit_price) VALUES (?, ?, ?, ?)";
            PreparedStatement pstmDetail = connection.prepareStatement(sqlDetail);
            pstmDetail.setString(1, orderDTO.getOrderId());
            pstmDetail.setString(2, detail.getItemCode());
            pstmDetail.setInt(3, detail.getQty());
            pstmDetail.setDouble(4, detail.getUnitPrice());

            if (!(pstmDetail.executeUpdate() > 0)) {
                return false;
            }

           
            String sqlItem = "UPDATE ITEM SET qty = qty - ? WHERE item_id = ?";
            PreparedStatement pstmItem = connection.prepareStatement(sqlItem);
            pstmItem.setInt(1, detail.getQty());
            pstmItem.setString(2, detail.getItemCode());

            if (!(pstmItem.executeUpdate() > 0)) {
                return false;
            }
        }
        return true;
    }

    

public void printorderReport() throws SQLException, JRException {
        
        Connection conn = DBConnection.getInstance().getConnection();
        
        InputStream inputStream = getClass().getResourceAsStream("/lk/ijse/electromart1/reports/order_report.jrxml");
        
        JasperReport jr = JasperCompileManager.compileReport(inputStream);
        
        JasperPrint jp = JasperFillManager.fillReport(jr, null, conn); 
    
        JasperViewer.viewReport(jp,false);

    }

}

    