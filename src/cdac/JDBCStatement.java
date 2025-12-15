package cdac;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCStatement {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_Management", "root", "alok6807");

        Statement smt = con.createStatement();
        String q1 = "select * from books";

        ResultSet rs = smt.executeQuery(q1);

     
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("| %-7s | %-20s | %-20s | %-6s | %-10s |\n",
                "ID", "Title", "Author", "Price", "Category");
        System.out.println("--------------------------------------------------------------------------");

       
        while (rs.next()) {
            System.out.printf("| %-7d | %-20s | %-20s | %-6d | %-10s |\n",
                    rs.getInt("bookId"),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getInt(4),
                    rs.getString(5));
        }

        System.out.println("--------------------------------------------------------------------------");

        rs.close();
        con.close();
    }
}