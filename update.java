package jbdclearn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class update{

    public static void updateStudent() {

        Scanner sc = new Scanner(System.in);

        Connection con = null;
        PreparedStatement ps = null;

        try {

            con = Utility.getConnection();

            String sql = "UPDATE STUDENTINFO SET SNAME=?, SAGE=?, SCITY=? WHERE ID=?";

            ps = con.prepareStatement(sql);

            System.out.print("Enter Student ID to Update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New City: ");
            String city = sc.nextLine();

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, city);
            ps.setInt(4, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student Updated Successfully.");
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