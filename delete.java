package jbdclearn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class delete {

    public static void deleteStudent() {

        Scanner sc = new Scanner(System.in);

        Connection con = null;
        PreparedStatement ps = null;

        try {

            con = Utility.getConnection();

            String sql = "DELETE FROM STUDENTINFO WHERE ID=?";

            ps = con.prepareStatement(sql);

            System.out.print("Enter Student ID to Delete: ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student Deleted Successfully.");
            } else {
                System.out.println("Student ID Not Found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {

            try {
                if (ps != null)
                    ps.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

            Utility.closeConnection(con);
        }
    }
}