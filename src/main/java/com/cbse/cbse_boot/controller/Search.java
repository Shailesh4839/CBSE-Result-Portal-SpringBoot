package com.cbse.cbse_boot.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cbse.cbse_boot.model.StudentMarks;
import com.cbse.cbse_boot.repository.StudentMarksRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class Search {

    @Autowired
    private StudentMarksRepository studentMarksRepo;
    private String getGrade(int m) {
        if (m >= 90) return "A";
        else if (m >= 80) return "B";
        else if (m >= 70) return "C";
        else if (m >= 60) return "D";
        else if (m >= 33) return "E";
        else return "F"; // 33 se kam par Fail
    }

    @GetMapping("/Search")
    public void searchStudentMarks(
            @RequestParam("roll") String roll,
            HttpServletRequest request, 
            HttpServletResponse response) throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            Optional<StudentMarks> optionalStudent = studentMarksRepo.findById(roll);

            out.println("<html><head><style>");
            out.println("body { font-family: sans-serif; background: #f4f4f4; text-align: center; }");
            out.println(".box { width: 550px; margin: 40px auto; background: white; padding: 30px; border: 2px solid #003366; border-radius: 10px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); }");
            out.println(".details { text-align: left; padding-left: 20px; line-height: 2.2; margin-bottom: 25px; font-size: 16px; }");
            out.println("table { width: 100%; border-collapse: collapse; }");
            out.println("th, td { border: 1px solid #999; padding: 12px; text-align: center; }");
            out.println("th { background: #003366; color: white; }");
            out.println(".pass { color: green; font-weight: bold; font-size: 28px; margin-top: 15px; }");
            out.println(".fail { color: red; font-weight: bold; font-size: 28px; margin-top: 15px; }");
            out.println("button { padding: 10px 20px; cursor: pointer; margin: 5px; }");
            out.println("</style></head><body>");

            if (optionalStudent.isPresent()) {
                StudentMarks student = optionalStudent.get();

                String name = student.getName();
                String sClass = student.getStudentClass();
                String finalDob = "N/A";
                if (student.getDob() != null) {
                    finalDob = student.getDob().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                }

                int e = student.getEnglish();
                int m = student.getMaths();
                int h = student.getHindi();
                int a = student.getArts();

                int total = e + m + h + a;
                double per = total / 4.0;
                String status = (per >= 33) ? "PASS" : "FAIL";
                String color = (per >= 33) ? "pass" : "fail";

                out.println("<div class='box'>");
                out.println("<h2 style='color:#003366; margin-bottom: 20px;'>CBSE RESULT 2026</h2><hr style='margin-bottom: 25px;'>");

                out.println("<div class='details'>");
                out.println("<b>Roll No:</b> " + roll + "<br>");
                out.println("<b>Name:</b> " + name.toUpperCase() + "<br>");
                out.println("<b>DOB:</b> " + finalDob + "<br>");
                out.println("<b>Class:</b> " + sClass + "</div>");

                out.println("<table>");
                out.println("<tr><th>Subject</th><th>Marks</th><th>Grade</th></tr>");
                out.println("<tr><td>English</td><td>" + e + "</td><td>" + getGrade(e) + "</td></tr>");
                out.println("<tr><td>Maths</td><td>" + m + "</td><td>" + getGrade(m) + "</td></tr>");
                out.println("<tr><td>Hindi</td><td>" + h + "</td><td>" + getGrade(h) + "</td></tr>");
                out.println("<tr><td>Arts</td><td>" + a + "</td><td>" + getGrade(a) + "</td></tr>");
                out.println("<tr style='background:#f9f9f9; font-weight:bold;'><td>Total</td><td>" + total + " / 400</td><td>-</td></tr>");
                out.println("</table>");

                out.println("<h3 style='margin-top: 25px;'>Percentage: " + new DecimalFormat("0.00").format(per) + "%</h3>");
                out.println("<div class='" + color + "'>STATUS: " + status + "</div><br>");

                out.println("<div style='border-top: 1px solid #ccc; padding-top: 15px;'>");
                out.println("<button onclick='window.print()'>Print Marksheet</button> ");
                out.println("<a href='index.html'><button>Back</button></a>");
                out.println("</div></div>");

            } else {
                out.println("<div class='box'><h2>Roll Number Not Found!</h2><br><a href='index.html'><button>Try Again</button></a></div>");
            }

            out.println("</body></html>");

        } catch (Exception ex) {
            out.println("Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}