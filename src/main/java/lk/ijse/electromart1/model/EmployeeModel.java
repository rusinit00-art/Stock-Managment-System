package lk.ijse.electromart1.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import lk.ijse.electromart1.db.DBConnection;
import lk.ijse.electromart1.dto.EmployeeDTO;
import lk.ijse.electromart1.util.CrudUtil;

public class EmployeeModel {

    public boolean addEmployee(EmployeeDTO employeeDTO) throws SQLException {
        
        boolean result = CrudUtil.execute("INSERT INTO EMPLOYEE (name, job_role, salary, contact) VALUES (?,?,?,?)", employeeDTO.getName(), employeeDTO.getJob_role(), employeeDTO.getSalary(),employeeDTO.getContact() );
        return result;
    }
    
    public EmployeeDTO searchEmployee(String id) throws SQLException {
    
        
        ResultSet rs = CrudUtil.execute("SELECT * FROM EMPLOYEE WHERE emp_id=?", Integer.parseInt(id));
        
        EmployeeDTO employeeDTO = null;
        
        if(rs.next()) {
            int empId = rs.getInt("emp_id");
            String empName = rs.getString("name");
            String empJob_role = rs.getString("job_role");
            String empContact = rs.getString("contact");
            double empSalary = rs.getDouble("salary");

            employeeDTO = new EmployeeDTO(empId, empName, empJob_role, empSalary, empContact);
        }
        
        return employeeDTO;
        
    }
    
    public boolean updateEmployee(EmployeeDTO employeeDTO) throws SQLException  {
   
            boolean result = CrudUtil.execute("UPDATE EMPLOYEE SET name=?, job_role=?, salary=?, contact=? WHERE emp_id=?",employeeDTO.getName(),employeeDTO.getJob_role(), employeeDTO.getSalary(), employeeDTO.getContact(),  employeeDTO.getEmp_id());
            return result;
    }
    
    public boolean deleteEmployee(String id) throws SQLException {
    
            boolean result = CrudUtil.execute("DELETE FROM EMPLOYEE WHERE emp_id=?", id);
            return result;
            
    }
    
    public List<EmployeeDTO> getAllEmployees() throws SQLException {
        
        ResultSet rs = CrudUtil.execute("SELECT * FROM EMPLOYEE");
        
        List<EmployeeDTO> employeeList = new ArrayList<>();
        
        while(rs.next()) {
            int id = rs.getInt("emp_id");
            String name = rs.getString("name");
            String jobrole = rs.getString("job_role");
            String contact = rs.getString("contact");
            double salary = rs.getDouble("salary");

            
            EmployeeDTO employeeDTO = new EmployeeDTO(id, name, jobrole, salary, contact);
            employeeList.add(employeeDTO);
        }
        
        return employeeList;
    }
}

