package com.amazon;
import java.sql.*;
import java.util.Scanner;

public class AugConnection {
    private static final String url = "jdbc:mysql://localhost:3306/test";
    private static final String user = "root";
    private static final String pass = "Durga@88";

    public static void main(String[] args) {
        Connection con = null;
        CallableStatement cst = null;
        ResultSet rs = null;
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
            System.out.println("Connected successfully!");
            
            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt();

            String sql = "{CALL getstudentsById(?)}";
            cst = con.prepareCall(sql);

            cst.setInt(1, studentId);

            rs = cst.executeQuery();

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("\n--- Student Details ---");
                System.out.print("ID   : " + rs.getInt("id")+"\t");
                System.out.print("Name : " + rs.getString("branch")+"\t");
                System.out.print("Age  : " + rs.getInt("strngth")+"\t");
            }

            if (!found) {
                System.out.println("No student found with ID: " + studentId);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (cst != null) cst.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
            
        }
    }
}