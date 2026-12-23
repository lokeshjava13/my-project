package com.rythu;
import java.io.*; 
import jakarta.servlet.annotation.*; 
import jakarta.servlet.http.*; 
import java.sql.*;
@WebServlet("/ToggleProductServlet")
public class ToggleProductServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
    int id = Integer.parseInt(req.getParameter("id"));
    try{
      Connection con = DBConnection.getConnection();
      PreparedStatement ps = con.prepareStatement("UPDATE products SET status = IF(status='ACTIVE','PAUSED','ACTIVE') WHERE id=?");
      ps.setInt(1,id); ps.executeUpdate(); con.close();
      res.sendRedirect("FarmerServlet");
    }catch(Exception e){ e.printStackTrace(); }
  }
}