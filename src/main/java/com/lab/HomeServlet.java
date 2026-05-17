package com.lab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

  @WebServlet(urlPatterns = {"/home/index", "/home/about", "/home/contact"})

public class HomeServlet extends HttpServlet {

    @Override
protected void doGet(HttpServletRequest req, HttpServletResponse res)
   throws ServletException, IOException {
    res.setContentType("text/html;charset=UTF-8");
    PrintWriter out = res.getWriter();
    String uri = req.getRequestURI();
    String content;
    if (uri.endsWith("/home/index"))      content = "Welcome to Home Page";
else if (uri.endsWith("/home/about"))     content = "About Us Page";
else                                      content = "Contact Page";
out.println("<h1>" + content + "</h1>");
   }

   @Override
   protected  void doPost(HttpServletRequest req, HttpServletResponse res )
     throws ServletException, IOException {
        res.setContentType("text/html;charset=UTF-8");
        res.getWriter().println("<h1>POST method is called</h1>");
     }

}

