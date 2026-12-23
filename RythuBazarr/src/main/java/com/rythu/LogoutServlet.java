package com.rythu;
import java.io.*; 
import jakarta.servlet.annotation.*; 
import jakarta.servlet.http.*;
@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
    req.getSession().invalidate(); res.sendRedirect("index.html");
  }
}