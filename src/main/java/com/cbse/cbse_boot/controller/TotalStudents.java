package com.cbse.cbse_boot.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;
import java.util.List;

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
public class TotalStudents {

    @Autowired
    private StudentMarksRepository studentMarksRepo;

    @GetMapping("/TotalStudents")
    public void getAllStudentsRecords(
            @RequestParam(value = "page", required = false, defaultValue = "1") String pageParam,
            HttpServletRequest request, 
            HttpServletResponse response) throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            int currentPage = Integer.parseInt(pageParam);
            int recordsPerPage = 5;
            List<StudentMarks> allStudents = studentMarksRepo.findAll();
            int totalRecords = allStudents.size();
            int totalPages = (int) Math.ceil((double) totalRecords / recordsPerPage);
            int fromIndex = (currentPage - 1) * recordsPerPage;
            int toIndex = Math.min(fromIndex + recordsPerPage, totalRecords);

            List<StudentMarks> pagedList = (fromIndex < totalRecords) 
                    ? allStudents.subList(fromIndex, toIndex) 
                    : List.of();
            out.println("<html><head><style>");
            out.println("body { font-family: Arial, sans-serif; background-color: #f4f4f4; margin: 0; padding: 20px; }");
            out.println(".header { background: #003366; color: white; padding: 15px; text-align: center; margin-bottom: 20px; }");
            out.println("table { width: 95%; margin: auto; border-collapse: collapse; background: white; box-shadow: 0 0 10px rgba(0,0,0,0.1); }");
            out.println("th, td { border: 1px solid #ddd; padding: 10px; text-align: center; }");
            out.println("th { background-color: #003366; color: white; }");
            out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
            out.println(".pass { color: green; font-weight: bold; }");
            out.println(".fail { color: red; font-weight: bold; }");
            out.println(".pagination { text-align: center; margin-top: 20px; }");
            out.println(".pagination a { color: #003366; padding: 8px 16px; text-decoration: none; border: 1px solid #ddd; margin: 0 4px; background: white; font-weight: bold; }");
            out.println(".pagination a.active { background-color: #003366; color: white; border: 1px solid #003366; }");
            out.println("</style></head><body>");

            out.println("<div class='header'><h1>All Students Result Records</h1></div>");
            out.println("<table>");
            out.println("<tr><th>Roll No</th><th>Name</th><th>DOB</th><th>Class</th><th>Eng</th><th>Maths</th><th>Hindi</th><th>Arts</th><th>Total (400)</th><th>Percentage</th><th>Division</th></tr>");

            if (!pagedList.isEmpty()) {
                for (StudentMarks student : pagedList) {
                    String roll = student.getRoll();
                    String name = student.getName();
                    String cls = student.getStudentClass();
                    
                    String finalDob = "N/A";
                    if (student.getDob() != null) {
                        finalDob = student.getDob().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                    }

                    int eng = student.getEnglish();
                    int mat = student.getMaths();
                    int hin = student.getHindi();
                    int art = student.getArts();

                    int total = eng + mat + hin + art;
                    double per = (total / 400.0) * 100;

                    String division;
                    String cssClass = "pass";
                    if (per >= 60) division = "1st Division";
                    else if (per >= 45) division = "2nd Division";
                    else if (per >= 33) division = "3rd Division";
                    else {
                        division = "Fail";
                        cssClass = "fail";
                    }

                    out.println("<tr>");
                    out.println("<td>" + roll + "</td>");
                    out.println("<td>" + (name != null ? name.toUpperCase() : "") + "</td>");
                    out.println("<td>" + finalDob + "</td>");
                    out.println("<td>" + cls + "</td>");
                    out.println("<td>" + eng + "</td>");
                    out.println("<td>" + mat + "</td>");
                    out.println("<td>" + hin + "</td>");
                    out.println("<td>" + art + "</td>");
                    out.println("<td><b>" + total + "</b></td>");
                    out.println("<td>" + String.format("%.2f", per) + "%</td>");
                    out.println("<td class='" + cssClass + "'>" + division + "</td>");
                    out.println("</tr>");
                }
            } else {
                out.println("<tr><td colspan='11'>No Records Found</td></tr>");
            }
            out.println("</table>");
            out.println("<div class='pagination'>");
            for (int i = 1; i <= totalPages; i++) {
                String activeCls = (i == currentPage) ? "class='active'" : "";
                out.println("<a " + activeCls + " href='" + request.getContextPath() + "/TotalStudents?page=" + i + "'>" + i + "</a>");
            }
            out.println("</div>");

            out.println("<br><a href='index.html' style='text-align:center; display:block; margin-top:20px; color:#003366; text-decoration:none; font-weight:bold;'>&#8592; Back to Home</a>");
            out.println("</body></html>");

        } catch (Exception e) {
            out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
            e.printStackTrace();
        }
    }
}