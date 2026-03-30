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

/**
 *
 * @author Lenovo
 */
@WebServlet("/home")
public class HomeServlet extends HttpServlet {

     protected void doGet(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<html><head>");
        out.println("<title>Fashion Store</title>");

        // Bootstrap CDN
        out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css'>");

        out.println("</head><body class='bg-light'>");

        out.println("<div class='container text-center mt-5'>");
        out.println("<h1>Welcome to Fashion Store</h1>");
        out.println("<a href='login' class='btn btn-primary m-2'>Login</a>");
        out.println("<a href='register' class='btn btn-success m-2'>Register</a>");
        out.println("<a href='forgot' class='btn btn-warning m-2'>Forgot Password</a>");
        out.println("</div>");

        out.println("</body></html>");
    }
}
