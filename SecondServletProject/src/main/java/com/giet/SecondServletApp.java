package com.giet;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/allstudetdetails")
public class SecondServletApp extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String uname = request.getParameter("uname");
        String mail = request.getParameter("mail");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String gender = request.getParameter("gender");
        String[] languages = request.getParameterValues("lang");
        String city = request.getParameter("city");
        String age = request.getParameter("age");
        String dob = request.getParameter("date");

        out.println("<html><body>");
        out.println("<h2>Registration Details</h2>");
        out.println("<p><b>Username:</b> " + uname + "</p>");
        out.println("<p><b>Email:</b> " + mail + "</p>");
        out.println("<p><b>Phone:</b> " + phone + "</p>");
        out.println("<p><b>Password:</b> " + password + "</p>");
        out.println("<p><b>Gender:</b> " + gender + "</p>");
        

        if (languages != null) {
            out.print("<p><b>Languages:</b> ");
            for (String lang : languages) {
                out.print(lang + " ");
            }
            out.println("</p>");
        }

        out.println("<p><b>City:</b> " + city + "</p>");
        out.println("<p><b>Age:</b> " + age + "</p>");
        out.println("<p><b>DOB:</b> " + dob + "</p>");
        out.println("</body></html>");
    }
}
