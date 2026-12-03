package com.cbse.cbse_boot.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cbse.cbse_boot.model.StudentMarks;
import com.cbse.cbse_boot.repository.StudentMarksRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class EmailPage {

    @Autowired
    private StudentMarksRepository studentMarksRepo;

    @GetMapping("/EmailPage")
    public void showEmailPage(
            @RequestParam("roll") String roll,
            HttpServletRequest request,
            HttpServletResponse response) throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        Optional<StudentMarks> optionalStudent = studentMarksRepo.findById(roll);

        out.println("<html><head><title>Send Result via Email</title>");
        out.println("<style>");
        out.println("body { font-family: 'Segoe UI', Arial; background: #f0f2f5; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }");
        out.println(".card { background: white; padding: 30px; border-radius: 12px; box-shadow: 0 8px 24px rgba(0,0,0,0.1); text-align: center; width: 380px; }");
        out.println("input[type='email'] { width: 100%; padding: 12px; margin: 20px 0; border: 1px solid #ddd; border-radius: 6px; box-sizing: border-box; font-size: 16px; }");
        out.println(".btn { background: #28a745; color: white; padding: 12px; border: none; border-radius: 6px; cursor: pointer; font-weight: bold; width: 100%; font-size: 16px; }");
        out.println(".btn:hover { background: #218838; }");
        out.println("</style></head><body>");

        out.println("<div class='card'>");

        if (optionalStudent.isPresent()) {
            StudentMarks student = optionalStudent.get();
            int total = student.getEnglish() + student.getMaths() + student.getHindi() + student.getArts();

            out.println("<h2 style='color:#003366;'>Send Result on Email</h2>");
            out.println("<p>Sending Result for: <b>" + student.getName().toUpperCase() + "</b></p>");

            out.println("<form action='" + request.getContextPath() + "/SendMail' method='post'>");
            out.println("<input type='email' name='to_email' placeholder='Please Enter Your Email' required>");
            out.println("<input type='hidden' name='rollNo' value='" + student.getRoll() + "'>");
            out.println("<input type='hidden' name='studentName' value='" + student.getName() + "'>");
            out.println("<input type='hidden' name='engMark' value='" + student.getEnglish() + "'>");
            out.println("<input type='hidden' name='matMark' value='" + student.getMaths() + "'>");
            out.println("<input type='hidden' name='hinMark' value='" + student.getHindi() + "'>");
            out.println("<input type='hidden' name='artMark' value='" + student.getArts() + "'>");
            out.println("<input type='hidden' name='totalMarks' value='" + total + "'>");

            out.println("<button type='submit' class='btn'>Send Now Result</button>");
            out.println("</form>");
        } else {
            out.println("<h3 style='color:red;'>Student details not found!</h3>");
        }

        out.println("<br><a href='" + request.getContextPath() + "/index.html' style='display:block; margin-top:20px; color:#003366; text-decoration:none; font-weight:bold;'>&#8592; Back to Home</a>");
        out.println("</div></body></html>");
    }
}