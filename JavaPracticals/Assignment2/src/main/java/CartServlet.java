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
import java.util.List;
import java.sql.*;


/**
 *
 * @author Lenovo
 */
@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        PrintWriter out = res.getWriter();
        List<Integer> cart = (List<Integer>) req.getSession().getAttribute("cart");

        out.println("<h2>Cart</h2>");

        if(cart == null) {
            out.println("Empty");
            return;
        }

        for(Integer id : cart) {
            out.println("Product ID: "+id+"<br>");
        }

        out.println("<form method='post'>");
        out.println("<button>Checkout</button>");
        out.println("</form>");
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        HttpSession session = req.getSession();

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/fashion","root","root");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO order_master(order_datetime, session_id, total_amount, order_status) VALUES(NOW(),?,?,?)");

            ps.setString(1, session.getId());
            ps.setDouble(2, 1000);
            ps.setString(3, "Pending");

            ps.executeUpdate();

            res.getWriter().println("Order Placed!");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}