package com.lab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/login/form", "/login/check"})


public class LoginServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
             throws ServletException, IOException {
                res.setContentType("text/html;charset=UTF-8");
                PrintWriter out = res.getWriter();
                out.println("<form action ='/login/check' method='POST'>");
                out.println("Username: <input type='text' name='username'><br>");
                out.println("Password: <input type='password' name='password'><br>");
                out.println("Nam: <input type='radio' name='gender' value='Nam'>");
                out.println("Nu: <input type='radio' name='gender' value='Nu'><br>");
                out.println("<input type='checkbox', name='hobbies' value='Doc sach'> Doc sach");
                out.println("<input type='checkbox', name='hobbies', value='Gaming'> Gaming<br>");
                out.println("City: <select name='city'>");
                out.println("<option>Ha Noi </option>");
                out.println("<option>Da Nang </option>");
                out.println("<option>TP HCM </option>");

                out.println("</select><br>");
                out.println("<button type='submit'>Submit</button>");
                out.println("</form>");
              

                
             }

             @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String gender   = req.getParameter("gender");
        String city     = req.getParameter("city");
        String[] hobbies = req.getParameterValues("hobbies");
        if (!"123".equals(password)) {
            out.println("<p style='color:red'>Sai password!</p>");
        }
        out.println("<table border='1'>");
        out.println("<tr><td>Username</td><td>" + username + "</td></tr>");
        out.println("<tr><td>Gender</td><td>" + gender + "</td></tr>");
        out.println("<tr><td>City</td><td>" + city + "</td></tr>");
        String h = (hobbies != null) ? String.join(", ", hobbies) : "Khong chon";
        out.println("<tr><td>Hobbies</td><td>" + h + "</td></tr>");
        out.println("</table>");
    }
}
