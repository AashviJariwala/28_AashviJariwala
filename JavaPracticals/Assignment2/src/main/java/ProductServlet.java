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
import java.sql.*;

/**
 *
 * @author Lenovo
 */
@WebServlet("/product")
public class ProductServlet extends HttpServlet {
protected void doGet(HttpServletRequest req, HttpServletResponse res)
        throws IOException {

    res.setContentType("text/html");
    PrintWriter out = res.getWriter();

    out.println("<h2>Add Product</h2>");
    out.println("<form method='post'>");

    out.println("Name: <input name='name'/><br>");
    out.println("Price: <input name='price'/><br>");
    out.println("Unit: <input name='unit'/><br>");
    out.println("Discount: <input name='discount'/><br>");

    // 🔽 Dynamic Category Dropdown
    out.println("Category: <select name='category_id'>");

    try {
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/fashion", "root", "root");

        ResultSet rsCat = con.createStatement()
                .executeQuery("SELECT category_id, category_name FROM category_master");

        while (rsCat.next()) {
            out.println("<option value='" + rsCat.getInt("category_id") + "'>");
            out.println(rsCat.getString("category_name"));
            out.println("</option>");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    out.println("</select><br>");

    out.println("Stock: <input name='stock'/><br>");

    out.println("<button>Add</button>");
    out.println("</form><hr>");
}
protected void doPost(HttpServletRequest req, HttpServletResponse res)
        throws IOException {

    try {
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/fashion", "root", "root");

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO product_master(product_name, price, unit, discount, image, category_id, stock) VALUES(?,?,?,?,?,?,?)"
        );

        ps.setString(1, req.getParameter("name"));
        ps.setDouble(2, Double.parseDouble(req.getParameter("price")));
        ps.setString(3, req.getParameter("unit"));
        ps.setDouble(4, Double.parseDouble(req.getParameter("discount")));
        ps.setString(5, req.getParameter("image"));
        ps.setInt(6, Integer.parseInt(req.getParameter("category_id")));
        ps.setInt(7, Integer.parseInt(req.getParameter("stock")));

        ps.executeUpdate();

        res.sendRedirect("product");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}