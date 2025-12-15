package cdac;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCConnection {
	public static void main(String[] args) throws ClassNotFoundException,SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/student_management","root","alok6807");
		
		System.out.println("got connection");
		
		Statement smt= con.createStatement();
		String q1="select*from students";
		
		ResultSet rs= smt.executeQuery(q1);
		
		while(rs.next()) {
			
			System.out.println(rs.getInt("id")+" "+rs.getString(2)+" "+rs.getInt(3));
		}
		
		rs.close();
		
		con.close();
		
		
	}

}
