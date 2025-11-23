package edu.upc.eetac.dsa;

import edu.upc.eetac.dsa.model.Employee;

import java.sql.SQLException;
import java.util.List;

public interface IEmployeeDAO {

    public int addEmployee(String name, String surname, double salary) throws SQLException;
    public Employee getEmployee(int employeeID) throws SQLException;
    public void updateEmployee(int employeeID, String name, String surname, double salary) throws SQLException;
    public void deleteEmployee(int employeeID) throws SQLException;
    public List<Employee> getEmployees() throws SQLException;
    public List <Employee> getEmployeeByDept(int deptId) throws SQLException;
}
