package com.rythu;
import java.io.*; 
import jakarta.servlet.*; 
import jakarta.servlet.annotation.*; 
import jakarta.servlet.http.*; 
import java.sql.*;
@WebServlet("/BuyServlet")
public class BuyServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
    int pid = Integer.parseInt(req.getParameter("id"));
    double kg = Double.parseDouble(req.getParameter("kg"));
    HttpSession s = req.getSession();
    res.setContentType("text/html"); PrintWriter out = res.getWriter();
    try{
      Connection con = DBConnection.getConnection();
      PreparedStatement ps = con.prepareStatement("SELECT * FROM products WHERE id=?");
      ps.setInt(1,pid); ResultSet rs = ps.executeQuery(); rs.next();
      double price = rs.getDouble("price_per_kg");
      double total = price * kg;
      double delivery = 20;
      double grand = total + delivery;
      out.println("<!DOCTYPE html><html><head><title>Bill</title><link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'></head><body class='bg-light'>");
      out.println("<div class='container mt-5'><div class='row justify-content-center'><div class='col-md-6'><div class='card shadow p-4'><h3 class='text-center'>Your Bill</h3><hr>");
      out.println("<div class='d-flex justify-content-between'><span>Vegetable:</span><b>"+rs.getString("name")+"</b></div>");
      out.println("<div class='d-flex justify-content-between'><span>Farmer:</span><b>"+rs.getString("farmer_name")+"</b></div>");
      out.println("<div class='d-flex justify-content-between'><span>Quantity:</span><b>"+kg+" Kg</b></div>");
      out.println("<div class='d-flex justify-content-between'><span>Price per Kg:</span><b>Rs. "+price+"</b></div>");
      out.println("<div class='d-flex justify-content-between'><span>Item Total:</span><b>Rs. "+total+"</b></div>");
      out.println("<div class='d-flex justify-content-between'><span>Delivery:</span><b>Rs. "+delivery+"</b></div><hr>");
      out.println("<div class='d-flex justify-content-between fs-5'><span>Grand Total:</span><b class='text-success'>Rs. "+grand+"</b></div>");
      out.println("<p class='small text-muted mt-2'>Your phone & live location will be shared with farmer for delivery.</p>");
      out.println("<form action='PlaceOrderServlet' method='post'><input type='hidden' name='product_id' value='"+pid+"'><input type='hidden' name='kg' value='"+kg+"'><input type='hidden' name='total' value='"+grand+"'>");
      out.println("<button class='btn btn-success w-100 py-2 fw-bold mt-2'>Confirm - Cash on Delivery</button></form>");
      out.println("<a href='CustomerServlet' class='btn btn-outline-secondary w-100 mt-2'>Cancel</a>");
      out.println("</div></div></div></div></body></html>");
      con.close();
    }catch(Exception e){ out.println("Error: "+e.getMessage()); }
  }
}