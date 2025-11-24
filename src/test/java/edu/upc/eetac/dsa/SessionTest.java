package edu.upc.eetac.dsa;

import edu.upc.eetac.dsa.model.Employee;
import org.apache.log4j.Logger;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.rules.ExpectedException;

import javax.naming.NameNotFoundException;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public class SessionTest {

    static Logger log = Logger.getLogger(SessionTest.class);
    SessionLogged session;
@Before
    public void Init()
{
    Session buffer = FactorySession.openSession("es");

    session = new SessionLogged(buffer);
}

@After
public void End()
{
    session.close();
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
        if(res == null) return;

        Assert.assertEquals(res.getName(),
                "Pedro");
        Assert.assertEquals(res.getSurname(),
                "Lopez");
        Assert.assertTrue(res.getSalary() == 42);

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

    @Test//(expected = NameNotFoundException.class)
    public void deleteSessionTest()
    {
        int ID = 13;

        Employee res = (Employee) session.get(Employee.class,ID);

        session.delete(res);

    }

    @Test
    public void findAllTest()
    {
        List<Object> res = session.findAll(Employee.class); // no me deja castear colecciones...

        for(Object o : res)
        {
            Employee e = (Employee) o;

            log.info(e.getName());
        }
    }

    @Test
    public void customQueryTest()
    {
        String query = "SELECT * FROM Employee WHERE salary > ?";
        HashMap<String,Object> params = new HashMap<>();
        params.put("salary", 20.0);

        List<Object> res = session.query(query, Employee.class, params);

        for(Object o : res)
        {
            Employee e = (Employee) o;

            log.info(e.getName());
        }
    }
}
