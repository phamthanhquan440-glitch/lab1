package com.lab;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet(urlPatterns = {"/product/index", "/product/create",
                            "/product/edit/*", "/product/delete/*"})
public class ProductServlet extends HttpServlet {
    private static List<Product> list = new ArrayList<>();
    private static int nextId = 4;

    static {
        list.add(new Product(1, "Laptop Dell", 25000000));
        list.add(new Product(2, "Tai nghe ", 24000000));
        list.add(new Product(3, "Ban phim co", 2500000));

    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {
        String uri = req.getRequestURI();
        if (uri.endsWith("/product/index"))      showList(req, res);
        else if (uri.endsWith("/product/create"))   showCreateForm(req, res);     
        else if (uri.contains("/product/edit/"))    showEditForm(req, res);
else if (uri.contains("/product/delete/"))  deleteProduct(req, res);
    }
 
    private int parseId(String uri, String prefix) {
            return Integer.parseInt(
                uri.substring(uri.indexOf(prefix) + prefix.length()) );
            
    }


    private void showList(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        out.println("<h2>Danh sach san pham</h2>");
        out.println("<a href='/product/create'>+ Them moi</a>");
        out.println("<table border='1'>");
        out.println("<tr><th>ID</th><th>Ten</th><th>Gia</th><th>Thao tac</th></tr>");
        for (Product p : list) {
            out.println("<tr><td>" + p.getId() + "</td><td>" + p.getName() +
                "</td><td>" + p.getPrice() + "</td><td>" +
                "<a href='/product/edit/" + p.getId() + "'>Sua</a> " +
                "<a href='/product/delete/" + p.getId() + "'>Xoa</a></td></tr>");
        }
        out.println("</table>");
    }

    private void showCreateForm(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
       res.setContentType("text/html;charset=UTF-8");    
        PrintWriter out = res.getWriter();
        out.println("<form action='/product/create' method='POST'>");
        out.println("Ten: <input name='name'><br>");
        out.println("Gia: <input name='price'><br>");
        out.println("<button>Luu</button></form>");
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        int id = parseId(req.getRequestURI(), "/product/edit/");
        Product p = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        if (p == null) { out.println("Khong tim thay!"); return; }
        out.println("<form action='/product/edit/" + id + "' method='POST'>");
        out.println("Ten: <input name='name' value='" + p.getName() + "'><br>");
        out.println("Gia: <input name='price' value='" + p.getPrice() + "'><br>");
        out.println("<button>Luu</button></form>");
    }

    private void deleteProduct(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        int id = parseId(req.getRequestURI(), "/product/delete/");
        list.removeIf(p -> p.getId() == id);
        res.sendRedirect(req.getContextPath() + "/product/index");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String name  = req.getParameter("name");
        double price = Double.parseDouble(req.getParameter("price"));
        list.add(new Product(nextId++, name, price));
        res.sendRedirect(req.getContextPath() + "/product/index");
    }
}


