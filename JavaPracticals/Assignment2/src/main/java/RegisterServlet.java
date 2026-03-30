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
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        PrintWriter out = res.getWriter();

        int cap = (int)(Math.random()*9000)+1000;
        req.getSession().setAttribute("captcha", cap);

        out.println("<html><body>");
        out.println("<h2>Register</h2>");

        out.println("<form method='post'>");
        out.println("Username: <input name='username'/><br>");
        out.println("Password: <input type='password' name='password'/><br>");
        out.println("Email: <input name='email'/><br>");

        out.println("<h4>Captcha: "+cap+"</h4>");
        out.println("<input name='captcha'/><br>");

        out.println("<button>Register</button>");
        out.println("</form>");
        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        String cap = req.getParameter("captcha");
        String real = req.getSession().getAttribute("captcha").toString();

        if(!cap.equals(real)) {
            res.getWriter().println("Captcha Wrong");
            return;
        }

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/fashion","root","root");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO user_master(username, login_id, password, email) VALUES(?,?,?,?)");

            ps.setString(1, req.getParameter("username"));
            ps.setString(2, req.getParameter("username"));
            ps.setString(3, req.getParameter("password"));
            ps.setString(4, req.getParameter("email"));

            ps.executeUpdate();

            res.getWriter().println("Registered Successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}