package edu.upc.eetac.dsa;
import edu.upc.eetac.dsa.model.Deparment;
import edu.upc.eetac.dsa.model.Employee;
import edu.upc.eetac.dsa.util.QueryHelper;
import edu.upc.eetac.dsa.util.ResourceManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class ResourceTest {
    ResourceManager resource;
    @Before
    public void SetUp()
    {
        resource = ResourceManager.getInstance();
        resource.setVars("es");
    }

    @After
    public void TearDown()
    {
        resource = null;
    }

    @Test
    public void AddressTest()
    {
        String expected = "192.168.68.206"; // es la direccion de mi raspberry pi
        String real = resource.get("address");
        Assert.assertEquals(expected,real);
    }
}
