package com.giet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class ProjectName {
	public static final String url="jdbc:mysql://localhost:3306/hotel";
	public static final String uName="root";
	public static final String pwd="Durga@88";

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url,uName,pwd);
		System.out.println("connection established");
//		Statement s=con.createStatement();
//		String q="create table siddu(a int,b varchar(10), c varchar(20))";
//		String q= "insert into siddu(a,b,c) values(10,'name4','name3')";
//		s.executeUpdate(q);
		String q="select * from users";
		PreparedStatement ps=con.prepareStatement(q);
		ps.executeQuery(q);
		ResultSetMetaData rm=ps.getMetaData();
		int c=rm.getColumnCount();
		for(int i=1;i<=c;i++) {
			System.out.print(rm.getColumnName(i)+" ");
		}
		System.out.println("table is created successfully");
		

	}

}
