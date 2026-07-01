package jbdclearn;

import java.util.Scanner;

public class CRUD {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean flag = true;

        while (flag) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Student");
            System.out.println("2. Read Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    createStudent.create();
                    break;

                case 2:
                    read.readStudent();
                    break;

                case 3:
                    update.updateStudent();
                    break;

                case 4:
                    delete.deleteStudent();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    flag = false;
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }
        }

        sc.close();
    }
}