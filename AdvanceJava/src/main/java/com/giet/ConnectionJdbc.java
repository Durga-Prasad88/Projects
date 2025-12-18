package com.giet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionJdbc {
	public static final String name="jdbc:mysql://localhost:3306/test";
	public static final String userName="root";
	public static final String pwd="Durga@88";

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
        Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection(name,userName,pwd);
		Statement s= con.createStatement();
		s.addBatch("insert giet values(200,'kohli',50)");
		s.addBatch("insert giet values(200,'kohli',50)");
		s.addBatch("insert giet values(200,'kohli',50)");
		s.addBatch("insert giet values(200,'kohli',50)");
		s.executeBatch();
		System.out.println("Data has  inserted");
//		ResultSet rslt=s.executeQuery(q);
//		ResultSetMetaData rsmd=rslt.getMetaData();
//		int cc=rsmd.getColumnCount();
//		for(int i=1;i<=cc;i++) {
//			System.out.print(rsmd.getColumnName(i)+"\t");
//		}
//		System.out.println();
//		while(rslt.next()) {
//			for(int i=1;i<=cc;i++) {
//				System.out.print(rslt.getString(i)+"\t");
//			}
//			System.out.println();
//		}
//	    System.out.println(rslt);
		con.close();
		
	} 

}
