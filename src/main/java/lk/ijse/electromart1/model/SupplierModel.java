package lk.ijse.electromart1.model;

import lk.ijse.electromart1.db.DBConnection;
import lk.ijse.electromart1.dto.SupplierDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SupplierModel {

    public List<SupplierDTO> getAllSuppliers() throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM SUPPLIER";
        PreparedStatement pstm = connection.prepareStatement(sql);
        ResultSet resultSet = pstm.executeQuery();

        List<SupplierDTO> supplierList = new ArrayList<>();

        while (resultSet.next()) {
            String id = resultSet.getString("sup_id");
            String name = resultSet.getString("sup_name");
            String company = resultSet.getString("company");
            String nic = resultSet.getString("nic");
            String email = resultSet.getString("email");

            SupplierDTO dto = new SupplierDTO(id, name, company, nic, email);
            supplierList.add(dto);
        }
        return supplierList;
    }

    public boolean addSupplier(SupplierDTO dto) throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO SUPPLIER (sup_id, sup_name, company, nic, email) VALUES (?, ?, ?, ?, ?)";
        
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, dto.getSupId());
        pstm.setString(2, dto.getSupName());
        pstm.setString(3, dto.getCompany());
        pstm.setString(4, dto.getNic());
        pstm.setString(5, dto.getEmail());

        return pstm.executeUpdate() > 0;
    }

    public boolean updateSupplier(SupplierDTO dto) throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "UPDATE SUPPLIER SET sup_name = ?, company = ?, nic = ?, email = ? WHERE sup_id = ?";
        
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, dto.getSupName());
        pstm.setString(2, dto.getCompany());
        pstm.setString(3, dto.getNic());
        pstm.setString(4, dto.getEmail());
        pstm.setString(5, dto.getSupId());

        return pstm.executeUpdate() > 0;
    }

    public boolean deleteSupplier(String id) throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "DELETE FROM SUPPLIER WHERE sup_id = ?";
        
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, id);

        return pstm.executeUpdate() > 0;
    }

    public SupplierDTO searchSupplier(String id) throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM SUPPLIER WHERE sup_id = ?";
        
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, id);
        ResultSet resultSet = pstm.executeQuery();

        if (resultSet.next()) {
            return new SupplierDTO(
                resultSet.getString(1),
                resultSet.getString(2),
                resultSet.getString(3),
                resultSet.getString(4),
                resultSet.getString(5)
            );
        }
        return null;
    }
}

