package edu.upc.eetac.dsa;

import edu.upc.eetac.dsa.util.ResourceManager;
import edu.upc.eetac.dsa.util.Utils;
import org.apache.log4j.Logger;
import org.junit.Test;

import java.security.PublicKey;

public class UtilsTest {

    static Logger log = Logger.getLogger(UtilsTest.class);

    @Test
    public void orderTest()
    {
        String test = "Tres tristes tigres tragaban trigo en un trigal. En un trigal, tres tristes tigres tragaban trigo";
        String[] input = {"tragaban","trigal","tristes","Tres","tigres","trigo"};

        String[] output= Utils.computeOrder(test,input);

        for(int i = 0; i < output.length; i++) log.info(output[i]);
    }

    @Test
    public void urlTest()
    {
        ResourceManager rm = ResourceManager.getInstance();
        rm.setVars("es");
        log.info(Utils.formatUrl(rm));
    }
}
