package edu.upc.eetac.dsa;

import edu.upc.eetac.dsa.model.Employee;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.rules.ExpectedException;

import javax.naming.NameNotFoundException;

public class SessionTest {

    Session session;
@Before
    public void Init()
{
    Session buffer = FactorySession.openSession("es");

    session = new SessionLogged(buffer);
}

    @Test
    public void saveSessionTest()
    {
        Employee employee = new Employee("Wenjie", "Chen", 10);

        session.save(employee);
    }

    @Test
    public void selectSessionTest()
    {
        int ID = 1;

        Employee res = (Employee) session.get(Employee.class,ID);

        Assert.assertEquals(res.getName(),
                "Wenjie");
        Assert.assertEquals(res.getSurname(),
                "Chen");
        Assert.assertTrue(res.getSalary() == 10);

    }

    @Test
    public void updateSessionTest()
    {
        int ID = 1;
        Employee res = (Employee) session.get(Employee.class,ID);
        res.setName("Pedro");
        res.setSurname("Lopez");
        res.setSalary(42.0);

        session.update(res);
    }

    @Test(expected = NameNotFoundException.class)
    public void deleteSessionTest()
    {
        int ID = 13;

        Employee res = (Employee) session.get(Employee.class,ID);

        session.delete(res);

    }
}
