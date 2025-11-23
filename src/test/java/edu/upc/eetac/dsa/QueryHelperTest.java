package edu.upc.eetac.dsa;

import edu.upc.eetac.dsa.model.Deparment;
import edu.upc.eetac.dsa.model.Employee;
import edu.upc.eetac.dsa.util.QueryHelper;
import org.junit.Assert;
import org.junit.Test;

import java.lang.reflect.InvocationTargetException;

public class QueryHelperTest {


    @Test
    public void testQueryINSERT() {
        Assert.assertEquals("INSERT INTO Employee (ID, name, surname, salary) VALUES (?, ?, ?, ?)",
                QueryHelper.createQueryINSERT(new Employee("Juan", "lopez", 333333)));
    }

    @Test
    public void testQueryINSERT2() {
        Assert.assertEquals("INSERT INTO Deparment (ID, name, description) VALUES (?, ?, ?)",
                QueryHelper.createQueryINSERT(new Deparment("ENTEL", "ENGINYERIA TELEMÀTICA")));
    }

    @Test
    public void testQuerySELECT() {
        Assert.assertEquals("SELECT * FROM Employee WHERE ID = ?",
                QueryHelper.createQuerySELECT(new Employee("Juan", "lopez", 333333)));
    }

    @Test
    public void testQuerySELECT2() {
        Assert.assertEquals("SELECT * FROM Deparment WHERE ID = ?",
                QueryHelper.createQuerySELECT(new Deparment("ENTEL", "ENGINYERIA TELEMÀTICA")));
    }

    @Test
    public void testQueryUPDATE() throws NoSuchFieldException, IllegalAccessException {
        Assert.assertEquals("UPDATE Employee SET name='?',surname='?',salary='?' WHERE ID = ?",
                QueryHelper.createQueryUPDATE(new Employee("Juan", "lopez", 333333)));
    }

    @Test
    public void testQueryDELETE()
    {
        Assert.assertEquals("DELETE FROM Employee WHERE ID = ?",
                QueryHelper.createQueryDELETE(new Employee("Juan", "lopez", 333333)));
    }

    @Test
    public void testQuerySELECTID() throws NoSuchFieldException, ClassNotFoundException, IllegalAccessException, InvocationTargetException, NoSuchMethodException {
        Assert.assertEquals("SELECT ID FROM Employee WHERE name='Juan',surname='lopez',salary=333333",
                QueryHelper.createQuerySELECTID(new Employee("Juan", "lopez", 333333)));
    }

    @Test
    public void testQuerySELECTSOME()
    {
        Assert.assertEquals("SELECT * FROM Employee WHERE name = ?,surname = ?,salary = ?",
                QueryHelper.createQyerySELECTSOME(Employee.class));
    }
}
