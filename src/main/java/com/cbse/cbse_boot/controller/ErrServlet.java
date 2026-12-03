package com.cbse.cbse_boot.controller;

import java.io.IOException;
import java.io.PrintWriter;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class ErrServlet {

    @RequestMapping("/err")
    public void handleError(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Error</title></head>");
        out.println("<body style='font-family: Arial, sans-serif; text-align: center; padding-top: 50px; background-color: #f8f9fa;'>");
        out.println("<div style='width: 400px; margin: auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 4px 10px rgba(0,0,0,0.1); border-top: 5px solid red;'>");
        out.println("<h2 style='color: #dc3545;'>Invalid User ID or Password. Please try again.</h2>");
        out.println("<hr style='border: 0; border-top: 1px solid #eee; margin: 20px 0;'>");
        out.println("<a href='login.html' style='display: inline-block; padding: 10px 20px; background: #003366; color: white; text-decoration: none; border-radius: 5px; font-weight: bold;'>Try Login Again</a>");
        out.println("</div>");
        out.println("</body></html>");
    }
}