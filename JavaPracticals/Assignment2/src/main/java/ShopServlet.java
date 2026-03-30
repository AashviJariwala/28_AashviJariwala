/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lenovo
 */
@WebServlet("/shop")
public class ShopServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        PrintWriter out = res.getWriter();
        out.println("<h2>Shop</h2>");

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/fashion","root","root");

            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM product_master");

            while(rs.next()) {

                out.println("<form method='post'>");
                out.println(rs.getString("product_name")+" - ₹"+rs.getDouble("price"));
                out.println("<input type='hidden' name='id' value='"+rs.getInt("product_id")+"'/>");
                out.println("<button>Add</button>");
                out.println("</form><br>");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        out.println("<a href='cart'>View Cart</a>");
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        HttpSession session = req.getSession();
        List<Integer> cart = (List<Integer>) session.getAttribute("cart");

        if(cart == null) cart = new ArrayList<>();

        cart.add(id);
        session.setAttribute("cart", cart);

        res.sendRedirect("shop");
    }
}