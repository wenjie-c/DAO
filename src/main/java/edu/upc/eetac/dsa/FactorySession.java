package edu.upc.eetac.dsa;
import org.apache.log4j.Logger;


import edu.upc.eetac.dsa.util.ResourceManager;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class FactorySession {
    final static Logger log = Logger.getLogger(FactorySession.class);
    public static Session openSession() {


        Connection conn = getConnection();

        Session session = new SessionImpl(conn);

        return session;
    }



    private static Connection getConnection() {
        Connection conn = null;
        try {
            conn =
                    DriverManager.getConnection("jdbc:mysql://localhost/test?" +
                            "user=minty&password=greatsqldb");

        } catch (SQLException ex) {
            // handle any errors
            System.out.println("SQLException: " + ex.getMessage());
            System.out.println("SQLState: " + ex.getSQLState());
            System.out.println("VendorError: " + ex.getErrorCode());
        }
        return conn;
    }

    //region Mi propia implementacion
    public static Session openSession(String lang)
    {
        Connection conn = null;
        ResourceManager rm = ResourceManager.getInstance();
        rm.setVars(lang);
        String url = String.format("jdbc:mariadb://%s:%s/%s?user=%s&password=%s",
                rm.get("address"),
                rm.get("port"),
                rm.get("db"),
                rm.get("user"),
                rm.get("password")
                );

        try {
            conn =
                    DriverManager.getConnection(url);

        } catch (SQLException ex) {
            // handle any errors
            log.error("SQLException: " + ex.getMessage());
            log.error("SQLState: " + ex.getSQLState());
            log.error("VendorError: " + ex.getErrorCode());
        }

        Session res = new SessionImpl(conn);
        return res;

    }
    //endrerion Mi propia implementacion
}
