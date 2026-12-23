package com.rythu;
import java.io.*; 
import jakarta.servlet.*; 
import jakarta.servlet.annotation.*; 
import jakarta.servlet.http.*; 
import java.sql.*;
@WebServlet("/EditProductServlet")
public class EditProductServlet extends HttpServlet {

  protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
    int id = Integer.parseInt(req.getParameter("id"));
    res.setContentType("text/html"); PrintWriter out = res.getWriter();
    try{
      Connection con = DBConnection.getConnection();
      PreparedStatement ps = con.prepareStatement("SELECT * FROM products WHERE id=?"); ps.setInt(1,id); ResultSet rs = ps.executeQuery(); rs.next();
      out.println("<!DOCTYPE html><html><head><title>Update Product</title><link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'></head><body class='bg-light'>");
      out.println("<div class='container mt-5'><div class='row justify-content-center'><div class='col-md-5'><div class='card shadow p-4'><h4>Update Vegetable</h4>");
      out.println("<form action='EditProductServlet' method='post'><input type='hidden' name='id' value='"+id+"'>");
      out.println("<label>Vegetable Name</label><input name='name' value='"+rs.getString("name")+"' class='form-control mb-2' required>");
      out.println("<label>Price Per Kg</label><input name='price' type='number' step='0.01' value='"+rs.getString("price_per_kg")+"' class='form-control mb-2' required>");
      out.println("<label>Stock Kg</label><input name='stock' type='number' step='0.5' value='"+rs.getString("stock_kg")+"' class='form-control mb-2' required>");
      out.println("<label>Image URL</label><input name='image' value='"+rs.getString("image_url")+"' class='form-control mb-2'>");
      out.println("<button class='btn btn-success w-100'>Update Now</button></form>");
      out.println("<a href='FarmerServlet' class='btn btn-outline-secondary w-100 mt-2'>Cancel</a></div></div></div></div></body></html>");
      con.close();
    }catch(Exception e){ out.println(e.getMessage()); }
  }

  protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
    int id = Integer.parseInt(req.getParameter("id"));
    String name = req.getParameter("name");
    double price = Double.parseDouble(req.getParameter("price"));
    double stock = Double.parseDouble(req.getParameter("stock"));
    String image = req.getParameter("image");
    try{
      Connection con = DBConnection.getConnection();
      PreparedStatement ps = con.prepareStatement("UPDATE products SET name=?, price_per_kg=?, stock_kg=?, image_url=? WHERE id=?");
      ps.setString(1,name); ps.setDouble(2,price); ps.setDouble(3,stock); ps.setString(4,image); ps.setInt(5,id);
      ps.executeUpdate(); con.close();
      res.sendRedirect("FarmerServlet");
    }catch(Exception e){ e.printStackTrace(); }
  }
}