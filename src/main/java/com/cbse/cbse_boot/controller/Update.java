package com.cbse.cbse_boot.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cbse.cbse_boot.model.StudentMarks;
import com.cbse.cbse_boot.repository.StudentMarksRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class Update {

    @Autowired
    private StudentMarksRepository studentMarksRepo;

    @PostMapping("/updateStudent")
    public void updateStudentMarks(
            @RequestParam("roll") String roll,
            @RequestParam("name") String name,
            @RequestParam("english") int eng,
            @RequestParam("maths") int mat,
            @RequestParam("hindi") int hin,
            @RequestParam("arts") int art,
            HttpServletRequest request, 
            HttpServletResponse response) throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            Optional<StudentMarks> optionalStudent = studentMarksRepo.findById(roll);

            if (optionalStudent.isPresent()) {
                StudentMarks student = optionalStudent.get();
                student.setName(name);
                student.setEnglish(eng);
                student.setMaths(mat);
                student.setHindi(hin);
                student.setArts(art);
                studentMarksRepo.save(student);

                response.setHeader("Refresh", "5;url=" + request.getContextPath() + "/update.html");
                out.println("<h2 style='color:green; text-align:center;'>Successfully Updated!</h2>");
            } else {
                out.println("<h2 style='color:red; text-align:center;'>Update Failed! Roll Number not found.</h2>");
            }

        } catch (Exception e) {
            out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
            e.printStackTrace();
        }
    }
}