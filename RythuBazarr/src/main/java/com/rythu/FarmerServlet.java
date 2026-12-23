package com.rythu;
import java.io.*; 
import jakarta.servlet.*; 
import jakarta.servlet.annotation.*; 
import jakarta.servlet.http.*; 
import java.sql.*;
@WebServlet("/FarmerServlet")
public class FarmerServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
    HttpSession s = req.getSession(false);
    if(s==null || s.getAttribute("user_id")==null){ res.sendRedirect("login.html?role=farmer"); return; }
    int farmerId = (int)s.getAttribute("user_id");
    String farmerName = (String)s.getAttribute("user_name");
    res.setContentType("text/html"); PrintWriter out = res.getWriter();
    out.println("<!DOCTYPE html><html><head><title>Farmer Dashboard</title><link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'></head><body class='bg-light'>");
    out.println("<nav class='navbar navbar-dark bg-success'><div class='container'><a class='navbar-brand fw-bold'>Rythu Bazar - Farmer</a><span class='text-white'>Welcome, "+farmerName+" | <a href='LogoutServlet' class='btn btn-light btn-sm'>Logout</a></span></div></nav>");
    out.println("<div class='container mt-4'><div class='row'><div class='col-md-4'><div class='card shadow p-3'><h5>Add New Vegetable</h5>");
    out.println("<form action='AddProductServlet' method='post'>");
    out.println("<input name='name' class='form-control mb-2' placeholder='Vegetable Name - Ex: Tomato' required>");
    out.println("<input name='price' type='number' step='0.01' class='form-control mb-2' placeholder='Price Per Kg' required>");
    out.println("<input name='stock' type='number' step='0.5' class='form-control mb-2' placeholder='Stock in Kg' required>");
    out.println("<input name='image' class='form-control mb-2' placeholder='Image URL'>");
    out.println("<button class='btn btn-success w-100 mt-2'>Post Vegetable</button></form></div></div>");
    out.println("<div class='col-md-8'><h5>My Products</h5>");
    try{
      Connection con = DBConnection.getConnection();
      PreparedStatement ps = con.prepareStatement("SELECT * FROM products WHERE farmer_id=? ORDER BY id DESC");
      ps.setInt(1, farmerId); ResultSet rs = ps.executeQuery();
      while(rs.next()){
        String status = rs.getString("status");
        String badge = status.equals("ACTIVE") ? "bg-success" : "bg-secondary";
        out.println("<div class='card shadow-sm p-3 mb-2'><div class='row align-items-center'>");
        out.println("<div class='col-md-2'><img src='"+rs.getString("image_url")+"' style='width:70px;height:70px;object-fit:cover;border-radius:10px;' onerror=\"this.src='https://via.placeholder.com/70'\"></div>");
        out.println("<div class='col-md-4'><b>"+rs.getString("name")+"</b><br><small>Rs."+rs.getString("price_per_kg")+" / Kg | Stock: "+rs.getString("stock_kg")+" Kg</small><br><span class='badge "+badge+"'>"+status+"</span></div>");
        out.println("<div class='col-md-6 text-end'>");
        out.println("<a href='ToggleProductServlet?id="+rs.getInt("id")+"' class='btn btn-warning btn-sm'>"+(status.equals("ACTIVE")?"Pause":"Resume")+"</a> ");
        out.println("<a href='EditProductServlet?id="+rs.getInt("id")+"' class='btn btn-primary btn-sm'>Update</a> ");
        out.println("<a href='DeleteProductServlet?id="+rs.getInt("id")+"' class='btn btn-danger btn-sm' onclick=\"return confirm('Delete?')\">Delete</a> ");
        out.println("</div></div></div>");
      }
      con.close();
    }catch(Exception e){ out.println("Error: "+e.getMessage()); }
    out.println("</div></div><div class='mt-4'><a href='FarmerOrdersServlet' class='btn btn-dark'>View My Orders</a></div></div></body></html>");
  }
}