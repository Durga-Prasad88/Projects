package com.giet;
import java.sql.*;
import java.util.*;

public class FormValidation1 {
    private static final String url = "jdbc:mysql://localhost:3306/test";
    private static final String user = "root";
    private static final String pass = "Durga@88";
   
    public static void main(String[] args) {
        Connection con = null;
        
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully....!");
            
            
            con = DriverManager.getConnection(url, user, pass);
            
            if(con != null) {
                System.out.println("Connection successful....!");
                
                
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter username = ");
                String uname = sc.nextLine();
                System.out.println("Enter password = ");
                String pas = sc.nextLine();
                
                
                String selectQuery = "SELECT * FROM login where username=? AND password=?";
                PreparedStatement stmt = con.prepareStatement(selectQuery);
                stmt.setString(1,uname);
                stmt.setString(2,pas);
                ResultSet rs = stmt.executeQuery();
                            
                if(rs.next()) {
                    System.out.println("Login Successful!");
                } else {
                    System.out.println("Login Failed!");
                }
            }
        }
        catch(Exception ex){
            System.out.println("Error: " + ex);
        }
        }
    }
