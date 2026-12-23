package com.rythu;
import java.io.*; 
import jakarta.servlet.*; 
import jakarta.servlet.annotation.*; 
import jakarta.servlet.http.*; 
import java.sql.*;
@WebServlet("/CustomerServlet")
public class CustomerServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
    HttpSession s = req.getSession(false);
    if(s==null || s.getAttribute("user_id")==null){ res.sendRedirect("login.html?role=customer"); return; }
    String custName = (String)s.getAttribute("user_name");
    res.setContentType("text/html"); PrintWriter out = res.getWriter();
    out.println("<!DOCTYPE html><html><head><title>Buy Vegetables</title><link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'></head><body class='bg-light'>");
    out.println("<nav class='navbar navbar-dark bg-success'><div class='container'><a class='navbar-brand fw-bold'>Rythu Bazar - Customer</a><span class='text-white'>Welcome, "+custName+" | <a href='LogoutServlet' class='btn btn-light btn-sm'>Logout</a></span></div></nav>");
    out.println("<div class='container mt-4'><h4 class='fw-bold'>Fresh Vegetables From Farmers</h4><div class='row g-3'>");
    try{
      Connection con = DBConnection.getConnection();
      PreparedStatement ps = con.prepareStatement("SELECT * FROM products WHERE status='ACTIVE' AND stock_kg > 0 ORDER BY id DESC");
      ResultSet rs = ps.executeQuery();
      while(rs.next()){
        out.println("<div class='col-md-4'><div class='card shadow-sm h-100'>");
        out.println("<img src='"+rs.getString("image_url")+"' style='height:200px;object-fit:cover;' class='card-img-top' onerror=\"this.src='https://via.placeholder.com/300'\">");
        out.println("<div class='card-body'><h5>"+rs.getString("name")+"</h5>");
        out.println("<p class='mb-1'><b class='text-success'>Rs. "+rs.getString("price_per_kg")+" / Kg</b></p>");
        out.println("<p class='small text-muted mb-1'>Farmer: "+rs.getString("farmer_name")+" | Stock: "+rs.getString("stock_kg")+" Kg</p>");
        out.println("<form action='BuyServlet' method='get'><input type='hidden' name='id' value='"+rs.getInt("id")+"'>");
        out.println("<div class='input-group'><input type='number' name='kg' step='0.5' min='0.5' max='"+rs.getString("stock_kg")+"' class='form-control' placeholder='Kg' required>");
        out.println("<button class='btn btn-success'>Buy Now</button></div></form></div></div></div>");
      }
      con.close();
    }catch(Exception e){ out.println("Error: "+e.getMessage()); }
    out.println("</div></div></body></html>");
  }
}