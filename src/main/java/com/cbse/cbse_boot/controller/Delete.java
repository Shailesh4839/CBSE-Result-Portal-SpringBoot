package com.cbse.cbse_boot.controller;

import java.io.IOException;
import java.io.PrintWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cbse.cbse_boot.repository.StudentMarksRepository;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class Delete {

    @Autowired
    private StudentMarksRepository studentMarksRepo;

    @PostMapping("/Del")
    public void deleteStudentRecord(
            @RequestParam("roll") String roll,
            HttpServletResponse response) throws IOException {

        roll = roll.trim();
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            boolean isDeleted = false;
            if (studentMarksRepo.existsById(roll)) {
                studentMarksRepo.deleteById(roll);
                isDeleted = true;
                response.setHeader("Refresh", "5;url=delete.html");
            }
            out.println("<html><head><style>");
            out.println("body { font-family: 'Segoe UI', Arial, sans-serif; background: #f4f4f4; text-align: center; padding-top: 80px; }");
            out.println(".card { background: white; width: 450px; margin: auto; padding: 40px; border-radius: 12px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); border-top: 5px solid #d9534f; }");
            out.println("h2 { margin-top: 0; }");
            out.println("p { color: #555; font-size: 16px; line-height: 1.6; }");
            out.println(".btn-link { display: inline-block; margin-top: 20px; padding: 10px 20px; text-decoration: none; border-radius: 5px; font-weight: bold; }");
            out.println(".home-btn { background: #003366; color: white; }");
            out.println(".back-btn { background: #666; color: white; margin-left: 10px; }");
            out.println("</style></head><body>");

            out.println("<div class='card'>");

            if (isDeleted) {
                out.println("<h2 style='color: #d9534f;'>Record Deleted Successfully!</h2>");
                out.println("<p>The student record with <b>Roll No: " + roll + "</b> has been permanently removed from the system.</p>");
            } else {
                out.println("<h2 style='color: #f0ad4e;'>No Record Found!</h2>");
                out.println("<p>No data was deleted because <b>Roll No: " + roll + "</b> does not exist in our database. Please check and try again.</p>");
            }

            out.println("<hr style='border: 0; border-top: 1px solid #eee; margin: 25px 0;'>");
            out.println("<a href='delete.html' class='btn-link back-btn'>Delete Another</a>");
            out.println("</div>");

            out.println("</body></html>");

        } catch (Exception e) {
            out.println("<div class='card' style='border-top: 5px solid red;'>");
            out.println("<h2 style='color: red;'>System Error</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
            out.println("<a href='delete.html' class='btn-link back-btn'>Try Again</a>");
            out.println("</div>");
        }
    }
}