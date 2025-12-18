package com.giet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JConnection {
	public static final String url="jdbc:mysql://localhost:3306/test";
	public static final String uName="root";
	public static final String pwd="Durga@88";
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url,uName,pwd);
			System.out.println("connected");
//			String s="create table nani(a int,b varchar(20),c varchar(20))";
			String s="insert into nani(a,b,c) values(20,'avinash','av')";
//			String s="delete from nature where a=?";
//			PreparedStatement ps=con.prepareStatement(s);
//			ps.setInt(1, 20);
//			ps.execute();
			Statement q=con.createStatement();
			q.executeUpdate(s);
			ResultSet rs=q.executeQuety()
			System.out.println("table created");
		} catch(Exception e) {
			System.out.println(e);
		}
	}

}
