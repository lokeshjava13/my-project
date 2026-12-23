package com.rythu;
import java.io.*; 
import jakarta.servlet.annotation.*; 
import jakarta.servlet.http.*; 
import java.sql.*;
@WebServlet("/DeleteProductServlet")
public class DeleteProductServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
    int id = Integer.parseInt(req.getParameter("id"));
    int farmerId = (int)req.getSession().getAttribute("user_id");
    try{
      Connection con = DBConnection.getConnection();
      PreparedStatement ps = con.prepareStatement("DELETE FROM products WHERE id=? AND farmer_id=?");
      ps.setInt(1,id); ps.setInt(2,farmerId); ps.executeUpdate(); con.close();
      res.sendRedirect("FarmerServlet");
    }catch(Exception e){ e.printStackTrace(); }
  }
}