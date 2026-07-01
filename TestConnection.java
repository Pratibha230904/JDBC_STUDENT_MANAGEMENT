package jbdclearn;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        Connection con = Utility.getConnection();

        if (con != null) {
            System.out.println("Connection Successful");
            Utility.closeConnection(con);
        } else {
            System.out.println("Connection Failed");
        }
    }
}