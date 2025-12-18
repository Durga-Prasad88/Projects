package com.giet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/FirstServletApp")
public class FirstServletApp extends HttpServlet {
	 public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	        response.setContentType("text/html");
	        PrintWriter out = response.getWriter();
	        
	        String name = request.getParameter("name"); // from URL
	        out.println("<h2>Welcome (GET): " + name + "</h2>");
	    }

	    // Handles POST request
	    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	        response.setContentType("text/html");
	        PrintWriter out = response.getWriter();
	        
	        String name = request.getParameter("name"); // from form body
	        out.println("<h2>Welcome (POST): " + name + "</h2>");
	    }

}
