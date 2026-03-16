package lk.ijse.electromart1.controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.electromart1.dto.EmployeeDTO;
import lk.ijse.electromart1.model.EmployeeModel;
import lk.ijse.electromart1.util.NavigationUtil;

public class EmployeeController implements Initializable {

    @FXML
    private TextField idField;
    @FXML
    private TextField employeeName;
    @FXML
    private TextField employeeContact;
    @FXML
    private ComboBox<String> employeeJobrole; 
    @FXML
    private TextField employeeSalary;

    @FXML
    private TableView<EmployeeDTO> tableEmployee;
    @FXML
    private TableColumn<EmployeeDTO, Integer> colId;
    @FXML
    private TableColumn<EmployeeDTO, String> colName;
    @FXML
    private TableColumn<EmployeeDTO, String> colJobrole;
    @FXML
    private TableColumn<EmployeeDTO, String> colContact;
    @FXML
    private TableColumn<EmployeeDTO, Double> colSalary;

    private final EmployeeModel employeeModel = new EmployeeModel();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
       
        colId.setCellValueFactory(new PropertyValueFactory<>("emp_id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colJobrole.setCellValueFactory(new PropertyValueFactory<>("job_role"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contact"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));

        employeeJobrole.getItems().addAll("Manager", "Cashier", "Technician", "Sales");
        loadEmployeeTable();
    }

    @FXML
    private void backOnAction(ActionEvent event) {
        NavigationUtil.switchNavigation("/lk/ijse/electromart1/Dashboard.fxml", event);
    }

    @FXML
    private void addEmployee() {
        String name = employeeName.getText();
        String jobrole = employeeJobrole.getValue();
        String contact = employeeContact.getText();
        String salaryText = employeeSalary.getText();

        if (name.isEmpty() || jobrole == null || salaryText.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all fields!").show();
            return;
        }

        try {
            double salary = Double.parseDouble(salaryText);
            EmployeeDTO employeeDTO = new EmployeeDTO(0, name, jobrole, salary, contact);

            if (employeeModel.addEmployee(employeeDTO)) {
                new Alert(Alert.AlertType.INFORMATION, "Employee added successfully!").show();
                cleanFields();
                loadEmployeeTable();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to add employee!").show();
            }
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Invalid salary amount!").show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
     @FXML
    private void SearchEmployee(ActionEvent event) {
        String id = idField.getText();
        if (id.isEmpty()) return;

        try {
            EmployeeDTO employeeDTO = employeeModel.searchEmployee(id);
            if (employeeDTO != null) {
                employeeName.setText(employeeDTO.getName());
                employeeJobrole.setValue(employeeDTO.getJob_role()); 
                employeeSalary.setText(String.valueOf(employeeDTO.getSalary()));
                employeeContact.setText(employeeDTO.getContact());
            } else {
                new Alert(Alert.AlertType.ERROR, "Employee not found!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void UpdateEmployee() {
        try {
            int id = Integer.parseInt(idField.getText());
            String name = employeeName.getText();
            String jobrole = employeeJobrole.getValue();
            double salary = Double.parseDouble(employeeSalary.getText());
            String contact = employeeContact.getText();

            EmployeeDTO empDTO = new EmployeeDTO(id, name, jobrole, salary, contact);
            if (employeeModel.updateEmployee(empDTO)) {
                new Alert(Alert.AlertType.INFORMATION, "Employee updated!").show();
                cleanFields();
                loadEmployeeTable();
            } else {
                new Alert(Alert.AlertType.ERROR, "Update failed!").show();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Invalid input! Please check ID and Salary.").show();
        }
    }

    @FXML
    private void DeleteEmployee() {
        String id = idField.getText();
        if (id.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter an ID!").show();
            return;
        }
        try {
            if (employeeModel.deleteEmployee(id)) {
                new Alert(Alert.AlertType.INFORMATION, "Employee deleted!").show();
                cleanFields();
                loadEmployeeTable();
            } else {
                new Alert(Alert.AlertType.ERROR, "Delete failed!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cleanFields() {
        idField.clear();
        employeeName.clear();
        employeeJobrole.setValue(null);
        employeeContact.clear();
        employeeSalary.clear();
    }

    private void loadEmployeeTable() {
        try {
            List<EmployeeDTO> employeeList = employeeModel.getAllEmployees();
            ObservableList<EmployeeDTO> obList = FXCollections.observableArrayList(employeeList);
            tableEmployee.setItems(obList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

