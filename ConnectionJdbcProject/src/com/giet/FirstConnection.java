package com.giet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class FirstConnection {

	public static final String url="jdbc:mysql://localhost:3306/test";
	public static final String userName="root";
	public static final String pwd="Durga@88";

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url,userName,pwd);
		
		System.out.println("Connection established");
          con.close();
	}

}
