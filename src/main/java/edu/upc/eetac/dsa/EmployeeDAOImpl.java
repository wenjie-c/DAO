package edu.upc.eetac.dsa;

import edu.upc.eetac.dsa.model.Employee;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

public class EmployeeDAOImpl implements IEmployeeDAO {

    String lang = "es";

    public int addEmployee(String name, String surname, double salary) throws SQLException {
        Session session = null;
        int employeeID = 0;
        try {
            session = FactorySession.openSession(lang);
            Employee employee = new Employee(name, surname, salary);
            session.save(employee);
        }
        catch (Exception e) {
            // LOG
        }
        finally {
            session.close();
        }

        return employeeID;
    }


    public Employee getEmployee(int employeeID) throws SQLException {
        Session session = null;
        Employee employee = null;
        try {
            session = FactorySession.openSession(lang);
            employee = (Employee)session.get(Employee.class, employeeID);
        }
        catch (Exception e) {
            // LOG
        }
        finally {
            session.close();
        }

        return employee;
    }


    public void updateEmployee(int employeeID, String name, String surname, double salary) throws SQLException {
        Employee employee = this.getEmployee(employeeID);
        employee.setName(name);
        employee.setSurname(surname);
        employee.setSalary(salary);

        Session session = null;
        try {
            session = FactorySession.openSession(lang);
            session.update(Employee.class);
        }
        catch (Exception e) {
            // LOG
        }
        finally {
            session.close();
        }
    }


    public void deleteEmployee(int employeeID) throws SQLException {
        Employee employee = this.getEmployee(employeeID);
        Session session = null;
        try {
            session = FactorySession.openSession(lang);
            session.delete(Employee.class);
        }
        catch (Exception e) {
            // LOG
        }
        finally {
            session.close();
        }

    }


    public List<Employee> getEmployees() throws SQLException {
        Session session = null;
        List<Employee> employeeList=null;
        try {
            session = FactorySession.openSession(lang);
            employeeList = session.findAll(Employee.class);
        }
        catch (Exception e) {
            // LOG
        }
        finally {
            session.close();
        }
        return employeeList;
    }


    public List<Employee> getEmployeeByDept(int deptID) throws SQLException {

        Session session = null;
        List<Employee> employeeList=null;
        try {
            session = FactorySession.openSession(lang);

            HashMap<String, Integer> params = new HashMap<String, Integer>();
            params.put("deptID", deptID);

            employeeList = session.findAll(Employee.class, params);
        }
        catch (Exception e) {
            // LOG
        }
        finally {
            session.close();
        }
        return employeeList;
    }


}
