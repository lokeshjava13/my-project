package com.rythu;
import java.io.*; 
import jakarta.servlet.annotation.*; 
import jakarta.servlet.http.*; 
import java.sql.*;
@WebServlet("/AddProductServlet")
public class AddProductServlet extends HttpServlet {
  protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
    HttpSession s = req.getSession(false);
    int farmerId = (int)s.getAttribute("user_id");
    String farmerName = (String)s.getAttribute("user_name");
    String name = req.getParameter("name");
    double price = Double.parseDouble(req.getParameter("price"));
    double stock = Double.parseDouble(req.getParameter("stock"));
    String image = req.getParameter("image");
    if(image==null || image.isEmpty()) image = "https://via.placeholder.com/200";
    try{
      Connection con = DBConnection.getConnection();
      PreparedStatement ps = con.prepareStatement("INSERT INTO products(farmer_id,farmer_name,name,price_per_kg,stock_kg,image_url) VALUES(?,?,?,?,?,?)");
      ps.setInt(1,farmerId); ps.setString(2,farmerName); ps.setString(3,name); ps.setDouble(4,price); ps.setDouble(5,stock); ps.setString(6,image);
      ps.executeUpdate(); con.close();
      res.sendRedirect("FarmerServlet");
    }catch(Exception e){ e.printStackTrace(); }
  }
}