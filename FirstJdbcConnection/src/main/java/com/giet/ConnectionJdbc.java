package com.giet;

import java.sql.*;

public class ConnectionJdbc {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/practice","root","Durga@88");
		
		System.out.println("connection established");
		
	}

}
