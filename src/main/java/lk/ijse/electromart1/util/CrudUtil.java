package lk.ijse.electromart1.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import lk.ijse.electromart1.db.DBConnection;

public class CrudUtil {

     
    public static <T> T execute(Connection conn, String sql, Object... obj) throws SQLException {
        PreparedStatement ptsm = conn.prepareStatement(sql);
        
        for(int i=0; i<obj.length; i++) {
            ptsm.setObject(i+1, obj[i]);
        }
        
        if(sql.toLowerCase().startsWith("select")) {
            return (T) ptsm.executeQuery();
        } else {
            return (T) (Boolean) (ptsm.executeUpdate() > 0);
        }
    }

   public static <T> T execute(String sql, Object... obj) throws SQLException {
    
        Connection conn = DBConnection.getInstance().getConnection();
        return execute(conn, sql, obj); 
    }
}