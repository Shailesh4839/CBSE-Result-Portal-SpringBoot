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
public class FetchForUpdate {

    @Autowired
    private StudentMarksRepository studentMarksRepo;

    @GetMapping("/fetchUpdate")
    public void fetchStudentForUpdate(
            @RequestParam("roll") String roll,
            HttpServletRequest request,
            HttpServletResponse response) throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            Optional<StudentMarks> optionalStudent = studentMarksRepo.findById(roll);

            out.println("<html><head><style>");
            out.println("body { font-family: Arial; background: #f4f4f4; text-align: center; padding-top: 50px; }");
            out.println(".box { width: 400px; margin: auto; background: #eee; padding: 25px; border-radius: 10px; box-shadow: 0 0 10px #ccc; }");
            out.println(".row { display: flex; justify-content: space-between; align-items: center; margin-bottom: 15px; }");
            out.println("label { font-weight: bold; width: 100px; text-align: left; }");
            out.println("input { padding: 8px; width: 220px; border: 1px solid #ccc; border-radius: 4px; }");
            out.println(".btn { background: green; color: white; padding: 12px; width: 100%; border: none; border-radius: 4px; cursor: pointer; font-weight: bold; font-size: 16px; }");
            out.println(".back-link { display: block; margin-top: 20px; color: #003366; text-decoration: none; font-weight: bold; }");
            out.println("</style></head><body>");

            if (optionalStudent.isPresent()) {
                StudentMarks student = optionalStudent.get();

                out.println("<div class='box'>");
                out.println("<h3 style='margin-top:0;'>Edit Marks for " + student.getName().toUpperCase() + "</h3><hr><br>");

                out.println("<form action='" + request.getContextPath() + "/updateStudent' method='post'>");
                out.println("<div class='row'><label>Roll No:</label> <input type='text' name='roll' value='" + student.getRoll() + "' readonly style='background:#ddd;'></div>");
                out.println("<div class='row'><label>Name:</label> <input type='text' name='name' value='" + student.getName() + "' required></div>");
                out.println("<div class='row'><label>English:</label> <input type='number' name='english' value='" + student.getEnglish() + "' required></div>");
                out.println("<div class='row'><label>Maths:</label> <input type='number' name='maths' value='" + student.getMaths() + "' required></div>");
                out.println("<div class='row'><label>Hindi:</label> <input type='number' name='hindi' value='" + student.getHindi() + "' required></div>");
                out.println("<div class='row'><label>Arts:</label> <input type='number' name='arts' value='" + student.getArts() + "' required></div>");

                out.println("<input type='submit' value='Update Data' class='btn'>");
                out.println("<a href='" + request.getContextPath() + "/index.html' class='back-link'>&#8592; Back to Home</a>");
                out.println("</form></div>");

            } else {
                out.println("<div class='box'><h3>Roll No " + roll + " Not Found!</h3><br><a href='" + request.getContextPath() + "/update.html' class='back-link'>Try Again</a></div>");
            }

            out.println("</body></html>");

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}