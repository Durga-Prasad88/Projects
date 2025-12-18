package com.giet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SqlConnection {
	public static final String name="jdbc:mysql://localhost:3306/test";
	public static final String userName="root";
	public static final String pwd="Durga@88";

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con= DriverManager.getConnection(name,userName,pwd);
         System.out.println("connection established");
//         String query ="create table giet(id int,branch varchar(20),strngth int)";
         String add ="insert into giet values(?,?,?)";
         String ud="UPDATE giet SET strngth=30 WHERE branch='ece'";
         String delete="delete from giet where branch='student'";
         PreparedStatement s= con.prepareStatement(add);
         s.setInt(1, 56);
         s.setString(2,"Amazon");
         s.setInt(3,800);
         
         s.executeUpdate();
         con.close();
	}

}
