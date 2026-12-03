package com.cbse.cbse_boot.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cbse.cbse_boot.model.StudentMarks;
import com.cbse.cbse_boot.repository.StudentMarksRepository;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class addStudent {

    @Autowired
    private StudentMarksRepository studentMarksRepo;

    @PostMapping("/saveData")
    public void addStudentData(
            @RequestParam("roll") String roll,
            @RequestParam("name") String name,
            @RequestParam("class") String cls,
            @RequestParam("dob") String dob,
            @RequestParam("english") int eng,
            @RequestParam("maths") int mat,
            @RequestParam("hindi") int hin,
            @RequestParam("arts") int art,
            HttpServletResponse response) throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            StudentMarks student = new StudentMarks(roll, name, cls, LocalDate.parse(dob), eng, mat, hin, art);
            StudentMarks savedStudent = studentMarksRepo.save(student);

            if (savedStudent != null) {
                response.setHeader("Refresh", "5;url=addStudent.html");
            }
            out.println("<html><body style='font-family: Arial; text-align: center; padding-top: 50px; background-color: #f4f4f4;'>");
            out.println("<div style='width: 400px; margin: auto; background: white; padding: 20px; border-radius: 10px; box-shadow: 0 0 10px #ccc;'>");

            if (savedStudent != null) {
                out.println("<h2 style='color: green;'>&#10003; Success!</h2>");
                out.println("<p>Student <b>" + savedStudent.getName() + "</b> details saved successfully.</p>");
            } else {
                out.println("<h2 style='color: red;'>&#10008; Error!</h2>");
                out.println("<p>Could not save data. Please try again.</p>");
            }

            out.println("<hr></div></body></html>");

        } catch (Exception e) {
            out.println("<h3 style='color: red;'>Database Error: " + e.getMessage() + "</h3>");
            e.printStackTrace();
        }
    }
}