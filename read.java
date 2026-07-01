package jbdclearn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class read {

    public static void readStudent() {

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = Utility.getConnection();

            String sql = "SELECT * FROM STUDENTINFO";

            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            System.out.println("-------------------------------------------");
            System.out.println("ID\tNAME\tAGE\tCITY");
            System.out.println("-------------------------------------------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("ID") + "\t" +
                        rs.getString("SNAME") + "\t" +
                        rs.getInt("SAGE") + "\t" +
                        rs.getString("SCITY")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {

            try {
                if (rs != null)
                    rs.close();

                if (ps != null)
                    ps.close();

            } catch (Exception e) {
                e.printStackTrace();
            }

            Utility.closeConnection(con);
        }
    }
}