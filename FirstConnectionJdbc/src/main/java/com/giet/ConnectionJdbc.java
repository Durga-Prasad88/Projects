package com.giet;

import java.sql.*;

public class ConnectionJdbc {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/practice","root","Durga@88");
		
		System.out.println("connection established");
		String q="select * from product";
		CallableStatement cs=con.prepareCall("call getProduct(?)");
		cs.setInt(1, 102);
		ResultSet rs=cs.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getInt("pno")+" "+rs.getString("pname")+" "+rs.getInt("price"));
		}
			
	}

}
