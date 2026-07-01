package jbdclearn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class createStudent {

    public static void create() {

        Scanner sc = new Scanner(System.in);
        Connection con = null;
        PreparedStatement ps = null;

        try {

            con = Utility.getConnection();

            String sql = "INSERT INTO STUDENTINFO(ID, SNAME, SAGE, SCITY) VALUES(?,?,?,?)";

            ps = con.prepareStatement(sql);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Student Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student City: ");
            String city = sc.nextLine();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, city);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student Inserted Successfully.");
            } else {
                System.out.println("Insertion Failed.");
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