package com.rythu;
import java.io.*; 
import jakarta.servlet.annotation.*; 
import jakarta.servlet.http.*; 
import java.sql.*;
@WebServlet("/PlaceOrderServlet")
public class PlaceOrderServlet extends HttpServlet {
  protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
    HttpSession s = req.getSession();
    int custId = (int)s.getAttribute("user_id");
    String custName = (String)s.getAttribute("user_name");
    String custPhone = (String)s.getAttribute("user_phone");
    String custLoc = (String)s.getAttribute("user_location");
    int pid = Integer.parseInt(req.getParameter("product_id"));
    double kg = Double.parseDouble(req.getParameter("kg"));
    double total = Double.parseDouble(req.getParameter("total"));
    try{
      Connection con = DBConnection.getConnection();
      PreparedStatement ps1 = con.prepareStatement("SELECT * FROM products WHERE id=?"); ps1.setInt(1,pid); ResultSet rs = ps1.executeQuery(); rs.next();
      String pname = rs.getString("name"); int farmerId = rs.getInt("farmer_id");
      PreparedStatement ps = con.prepareStatement("INSERT INTO orders(product_id,product_name,farmer_id,customer_id,customer_name,customer_phone,customer_location,kg,total_price) VALUES(?,?,?,?,?,?,?,?,?)");
      ps.setInt(1,pid); ps.setString(2,pname); ps.setInt(3,farmerId); ps.setInt(4,custId); ps.setString(5,custName); ps.setString(6,custPhone); ps.setString(7,custLoc); ps.setDouble(8,kg); ps.setDouble(9,total);
      ps.executeUpdate();
      PreparedStatement ps2 = con.prepareStatement("UPDATE products SET stock_kg = stock_kg - ? WHERE id=?"); ps2.setDouble(1,kg); ps2.setInt(2,pid); ps2.executeUpdate();
      con.close();
      res.setContentType("text/html"); res.getWriter().println("<div style='text-align:center;margin-top:100px;font-family:Arial;'><h1>Order Placed Successfully!</h1><p>Farmer will contact you on "+custPhone+"</p><p>Payment: Cash on Delivery - Rs."+total+"</p><a href='CustomerServlet'>Continue Shopping</a></div>");
    }catch(Exception e){ e.printStackTrace(); }
  }
}