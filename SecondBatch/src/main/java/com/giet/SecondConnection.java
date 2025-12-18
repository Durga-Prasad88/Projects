package com.giet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class SecondConnection {
	public static final String url="jdbc:mysql://localhost:3306/test";
	public static final String userName="root";
	public static final String pwd="Durga@88";

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Connection con=DriverManager.getConnection(url,userName,pwd);
		
		System.out.println("Connection established");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter branch id :");
		int bid=sc.nextInt();
		System.out.println("enter branch name :");
		String bname=sc.next();
		System.out.println("enter strgth :");
		int strength=sc.nextInt();
		String ins="insert adity values(?,?,?)";	
		
		PreparedStatement s=con.prepareStatement(ins);
		s.setInt(1, bid);
		s.setString(2,bname);
		s.setInt(3,strength);
		s.execute();
		System.out.println("data inserted");
          con.close();
	}

}
