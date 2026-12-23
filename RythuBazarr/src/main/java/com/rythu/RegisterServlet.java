package com.rythu;
import java.io.*; 
import jakarta.servlet.*; 
import jakarta.servlet.annotation.*; 
import jakarta.servlet.http.*; 
import java.sql.*;
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
  protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
    String name = req.getParameter("name");
    String phone = req.getParameter("phone");
    String password = req.getParameter("password");
    String role = req.getParameter("role");
    String village = req.getParameter("village");
    String location = req.getParameter("location");
    try {
      Connection con = DBConnection.getConnection();
      PreparedStatement ps = con.prepareStatement("INSERT INTO users(name,phone,password,role,village,location) VALUES(?,?,?,?,?,?)");
      ps.setString(1,name); ps.setString(2,phone); ps.setString(3,password); ps.setString(4,role); ps.setString(5,village); ps.setString(6,location);
      ps.executeUpdate();
      con.close();
      res.sendRedirect("login.html?role="+role);
    } catch(Exception e){ e.printStackTrace(); res.getWriter().println("Error: "+e.getMessage()); }
  }
}