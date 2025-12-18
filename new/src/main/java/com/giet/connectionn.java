package com.giet;

import java.sql.*;

public class connectionn {

	public static final String url="jdbc:mysql://localhost:3306/prasad";
	public static final String userName="root";
	public static final String pwd="Durga@88";
	public static void main(String[] args) throws Exception 
	{
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection(url,userName,pwd);
		Statement s = con.createStatement();
		String q="create table product(id int,pname varchar(20),price int )";
		String q="insert into product(id,pname,price) values(?,?,?)";
		s.executeUpdate();
		PreparedStatement ps=con.prepareStatement();
		ps.setInt(1,101);
		ps.setString(2,"cupcake");
		ps.setInt(3,200);
		
	
        
		System.out.println("Connection Established");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		

	}

}
