package cdac;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBCPreparedStatement {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/student_management","root","alok6807");
		
		String q1= "select *from studnets where id=? ";
		
		PreparedStatement pmt= con.prepareStatement(q1);
		System.out.println("Enter the id to search:");
		Scanner sc= new Scanner(System.in);
		int no =sc.nextInt();
		pmt.setInt(1,no);
		ResultSet rs=pmt.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getInt("id")+" "+rs.getString(2)+" "+rs.getInt(3));
		}
		sc.close();
		rs.close();
	}
}
