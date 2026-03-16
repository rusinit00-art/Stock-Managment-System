package lk.ijse.electromart1.dto;

public class EmployeeDTO {
    private int emp_id;
    private String name;
    private String job_role;
    private double salary;
    private String contact;

    public EmployeeDTO(int emp_id, String name, String job_role, double salary, String contact) {
        this.emp_id = emp_id;
        this.name = name;
        this.job_role = job_role;
        this.salary = salary ;
        this.contact = contact;
    }

    public int getEmp_id() {
        return emp_id; 
    }
    
    public String getName() {
        return name; 
    }
    
    public String getJob_role() { 
        return job_role; 
    }
    
    public double getSalary() {
        return salary; 
    }
    
    public String getContact() { 
        return contact; 
    }

    public void setEmp_id(int emp_id) { 
        this.emp_id = emp_id; 
    }
    
    public void setName(String name) { 
        this.name = name; 
    }
    
    public void setJob_role(String jobrole) {
        this.job_role = job_role; 
    }
    
    public void setSalary(double salary) { 
        this.salary = salary; 
    }
    
    public void setContact(String contact) {
        this.contact = contact; 
    }
}

