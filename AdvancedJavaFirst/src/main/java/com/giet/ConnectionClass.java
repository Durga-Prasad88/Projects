package com.giet;
import java.sql.*;
import java.util.Scanner;

public class ConnectionClass {
    private static final String url = "jdbc:mysql://localhost:3306/test";
    private static final String user = "root";
    private static final String pass = "Durga@88";

    public static void main(String[] args) {
     Connection con=null;
     CallableStatement cst=null;
     ResultSet rslt=null;
     Scanner sc=new Scanner(System.in);
     
     try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con= DriverManager.getConnection(url,user,pass);
		System.out.println("Connection Established Successfully");
		
		System.out.println("Enter id: ");
		int id=sc.nextInt();
		cst=con.prepareCall("{CALL collection(?)}");
		cst.setInt(1, id);
		rslt=cst.executeQuery();
		
		boolean found=false;
	    while(rslt.next()) {
	    	found=true;
	    	System.out.println("id:"+rslt.getInt("id"));
	    	System.out.println("branch:"+rslt.getString("branch"));
	    	System.out.println("strength:"+rslt.getInt("strngth"));
	    }
	    if(!found) {
	      System.out.println("Result Not Found"+id);
	    }
	    
	} catch (Exception e) {
		e.printStackTrace();
	}
     finally{
    	 try {
			con.close();
			rslt.close();
			cst.close();
			sc.close();
		 } catch (SQLException e) {
			
			e.printStackTrace();
		 }
    	 
     }
    }
}