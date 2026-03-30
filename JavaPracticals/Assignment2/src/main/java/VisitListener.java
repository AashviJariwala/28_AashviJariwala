
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import java.sql.*;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

@WebListener
public class VisitListener implements HttpSessionListener {

    public void sessionCreated(HttpSessionEvent se) {

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/fashion","root","root");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO visit_log(session_id, visit_time) VALUES(?,NOW())");

            ps.setString(1, se.getSession().getId());
            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}