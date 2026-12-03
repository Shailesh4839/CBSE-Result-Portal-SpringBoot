package com.cbse.cbse_boot.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cbse.cbse_boot.model.StudentMarks;
import com.cbse.cbse_boot.repository.StudentMarksRepository;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class CBSEResult {

    @Autowired
    private StudentMarksRepository studentMarksRepo;

    private String calculateGrade(int m) {
        if (m >= 90) return "A";
        else if (m >= 75) return "B";
        else if (m >= 50) return "C";
        else if (m >= 33) return "D";
        else return "F";
    }

    @PostMapping("/Result")
    public void getStudentResult(
            @RequestParam("rollNo") String roll,
            HttpServletResponse response) throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            Optional<StudentMarks> optionalStudent = studentMarksRepo.findById(roll);

            out.println("<html><head><title>Student Result</title><style>");
            out.println("body { font-family: 'Segoe UI', Arial; background: #f4f4f4; text-align: center; }");
            out.println(".box { width: 600px; background: white; margin: 50px auto; padding: 30px; border: 2px solid #003366; border-radius: 12px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); }");
            out.println("table { width: 90%; margin: 20px auto; border-collapse: collapse; }");
            out.println("th, td { border: 1px solid #ddd; padding: 12px; text-align: center; }");
            out.println("th { background-color: #f8f9fa; color: #003366; }");
            out.println(".info-text { text-align: left; margin-left: 5%; font-size: 17px; line-height: 1.6; }");
            out.println(".pass { color: #28a745; font-weight: bold; font-size: 32px; }");
            out.println(".fail { color: #dc3545; font-weight: bold; font-size: 32px; }");
            out.println(".btn { padding: 10px 25px; background: #003366; color: white; border: none; border-radius: 5px; cursor: pointer; font-weight: bold; margin-top: 20px; }");
            out.println("</style></head><body>");

            if (optionalStudent.isPresent()) {
                StudentMarks student = optionalStudent.get();

                String name = student.getName();
                String cls = student.getStudentClass();
                
                String dob = "N/A";
                if (student.getDob() != null) {
                    dob = student.getDob().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                }

                int eng = student.getEnglish();
                int mat = student.getMaths();
                int hin = student.getHindi();
                int art = student.getArts();

                int total = eng + mat + hin + art;
                double per = total / 4.0;

                out.println("<div class='box'>");
                out.println("<h2 style='color:#003366; margin-bottom:10px;'>CBSE RESULT 2026</h2>");
                out.println("<hr style='width:90%; border:0.5px solid #eee;'>");

                out.println("<div class='info-text'>");
                out.println("<p><b>Roll No:</b> " + roll + "</p>");
                out.println("<p><b>Name:</b> " + name.toUpperCase() + "</p>");
                out.println("<p><b>DOB:</b> " + dob + "</p>");
                out.println("<p><b>Class:</b> " + cls + "</p>");
                out.println("</div>");

                out.println("<table>");
                out.println("<thead><tr><th>Subject</th><th>Marks</th><th>Grade</th></tr></thead>");
                out.println("<tbody>");
                out.println("<tr><td>English</td><td>" + eng + "</td><td>" + calculateGrade(eng) + "</td></tr>");
                out.println("<tr><td>Mathematics</td><td>" + mat + "</td><td>" + calculateGrade(mat) + "</td></tr>");
                out.println("<tr><td>Hindi</td><td>" + hin + "</td><td>" + calculateGrade(hin) + "</td></tr>");
                out.println("<tr><td>Arts</td><td>" + art + "</td><td>" + calculateGrade(art) + "</td></tr>");
                out.println("<tr style='background:#f9f9f9; font-weight:bold;'><td>Total</td><td colspan='2'>" + total + " / 400</td></tr>");
                out.println("</tbody></table>");

                out.println("<h3>Percentage: " + String.format("%.2f", per) + "%</h3>");

                if (per >= 33) {
                    out.println("<div class='pass'>STATUS: PASS</div>");
                } else {
                    out.println("<div class='fail'>STATUS: FAIL</div>");
                }

                out.println("<a href='excel?rollNo=" + roll + "' style='display:inline-block; padding: 10px 25px; background: #007bff; color: white; border-radius: 5px; text-decoration: none; font-weight: bold; margin-left: 10px;'>Download This Result (Excel)</a>");
                out.println("<br>");
                out.println("<a href='EmailPage?roll=" + roll + "&name=" + name + "&eng=" + eng + "&mat=" + mat + "&hin=" + hin + "&art=" + art + "&total=" + total + "' style='display:inline-block; padding: 10px 25px; background: #28a745; color: white; border-radius: 5px; text-decoration: none; font-weight: bold; margin-top: 10px;'>Send Result via Email</a>");

                out.println("<br><a href='index.html' style='display:block; margin-top:20px; color:#003366; text-decoration:none; font-weight:bold;'>&#8592; Back to Home</a>");
                out.println("</div>");

            } else {
                out.println("<div class='box'><h3>Roll Number not found!</h3><a href='index.html' class='btn'>Try Again</a></div>");
            }

            out.println("</body></html>");

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}