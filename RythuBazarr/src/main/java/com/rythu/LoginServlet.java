package com.rythu;
import java.io.*; 
import jakarta.servlet.*; 
import jakarta.servlet.annotation.*; 
import jakarta.servlet.http.*; 
import java.sql.*;
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {


  protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
    String phone = req.getParameter("phone");
    String password = req.getParameter("password");
    String role = req.getParameter("role");
    try {
      Connection con = DBConnection.getConnection();
      PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE phone=? AND password=? AND role=?");
      ps.setString(1, phone); ps.setString(2, password); ps.setString(3, role);
      ResultSet rs = ps.executeQuery();
      if(rs.next()){
        HttpSession s = req.getSession();
        s.setAttribute("user_id", rs.getInt("id"));
        s.setAttribute("user_name", rs.getString("name"));
        s.setAttribute("user_phone", rs.getString("phone"));
        s.setAttribute("user_role", role);
        s.setAttribute("user_location", rs.getString("location"));
        if(role.equals("farmer")) res.sendRedirect("FarmerServlet");
        else res.sendRedirect("CustomerServlet");
      } else {
        res.getWriter().println("<h3>Invalid Phone / Password / Role. <a href='login.html'>Try Again</a></h3>");
      }
      con.close();
    } catch(Exception e){ e.printStackTrace(); res.getWriter().println("Error: "+e.getMessage()); }
  }
}