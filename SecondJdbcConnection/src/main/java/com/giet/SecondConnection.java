package com.giet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SecondConnection {
	public static final String url="jdbc:mysql://localhost:3306/devasena";
	public static final String user="root";
	public static final String pwd="Durga@88";
	
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
        Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection(url,user,pwd);
		String q="select * from giet";
		PreparedStatement ps=con.prepareStatement(q);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getInt("id")+ " "
		                     + rs.getString("name")+" "
					          +rs.getString("email") );
		}
		System.out.println("connection established");
		con.close();

	}

}
