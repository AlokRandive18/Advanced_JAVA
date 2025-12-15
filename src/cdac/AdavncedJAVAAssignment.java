package cdac;


import java.sql.*;
import java.util.Scanner;

public class AdavncedJAVAAssignment {

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        con =  DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_management",
                "root",
                "alok6807"
        );

        while (true) {
            System.out.println("\n===== STUDENT CRUD MENU =====");
            System.out.println("1. Insert Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View Specific Student");
            System.out.println("5. View All Students");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: insertStudent(); break;
                case 2: updateStudent(); break;
                case 3: deleteStudent(); break;
                case 4: viewStudent(); break;
                case 5: viewAllStudents(); break;
                case 6: 
                    System.out.println("Exiting...");
                    con.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

  
    public static void insertStudent() throws Exception {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        String q = "INSERT INTO student VALUES (?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(q);

        pst.setInt(1, id);
        pst.setString(2, name);
        pst.setInt(3, age);
        pst.setString(4, city);

        int count = pst.executeUpdate();
        System.out.println(count + " record inserted.");
    }

    public static void updateStudent() throws Exception {

        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new City: ");
        String city = sc.nextLine();

        String q = "UPDATE student SET city = ? WHERE id = ?";
        PreparedStatement pst = con.prepareStatement(q);

        pst.setString(1, city);
        pst.setInt(2, id);

        int count = pst.executeUpdate();
        System.out.println(count + " record updated.");
    }

    public static void deleteStudent() throws Exception {

        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        String q = "DELETE FROM student WHERE id = ?";
        PreparedStatement pst = con.prepareStatement(q);
        pst.setInt(1, id);

        int count = pst.executeUpdate();
        System.out.println(count + " record deleted.");
    }

  
    public static void viewStudent() throws Exception {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        String q = "SELECT * FROM student WHERE id = ?";
        PreparedStatement pst = con.prepareStatement(q);
        pst.setInt(1, id);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            System.out.println("ID: " + rs.getInt(1));
            System.out.println("Name: " + rs.getString(2));
            System.out.println("Age: " + rs.getInt(3));
            System.out.println("City: " + rs.getString(4));
        } else {
            System.out.println("No student found!");
        }
    }

    public static void viewAllStudents() throws Exception {

        String q = "SELECT * FROM student";
        PreparedStatement pst = con.prepareStatement(q);

        ResultSet rs = pst.executeQuery();

        System.out.println("\nID\tName\t\tAge\tCity");
        System.out.println("--------------------------------------");

        while (rs.next()) {
            System.out.println(rs.getInt(1) + "\t" +
                               rs.getString(2) + "\t\t" +
                               rs.getInt(3) + "\t" +
                               rs.getString(4));
        }
    }
}