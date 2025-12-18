package com.giet;
import java.sql.*;
import java.util.*;

public class LoginValidationForm {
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
                
                
                String selectQuery = "SELECT * FROM login";
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery(selectQuery);
                
                boolean found = false;
                while(rs.next()) {
                    String un = rs.getString("username");
                    String ps = rs.getString("password");

                    if((uname.equals(un))&& (pas.equals(ps))) {
                        found = true;
                        break;
                    }
                }
                
                if(found) {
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
