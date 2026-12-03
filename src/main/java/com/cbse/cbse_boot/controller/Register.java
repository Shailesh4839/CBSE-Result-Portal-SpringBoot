package com.cbse.cbse_boot.controller;

import java.io.IOException;
import java.io.PrintWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.cbse.cbse_boot.model.Student;
import com.cbse.cbse_boot.repository.StudentRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class Register {

    @Autowired
    private StudentRepository studentRepo;

    @PostMapping("/reg")
    public void registerUser(
            @RequestParam("userid") String uid,
            @RequestParam("pass") String pass,
            @RequestParam("photo") MultipartFile photo,
            HttpServletRequest req, 
            HttpServletResponse res) throws ServletException, IOException {

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();

        try {
            byte[] photoBytes = null;
            if (photo != null && !photo.isEmpty()) {
                photoBytes = photo.getBytes();
            }
            Student student = new Student(uid, pass, photoBytes);
            Student savedStudent = studentRepo.save(student);

            out.println("<html><body style='text-align:center; padding-top:100px; font-family:Arial;'>");
            if (savedStudent != null) {
                res.setHeader("Refresh", "4;url=" + req.getContextPath() + "/login.html");
                out.println("<h2 style='color:green;'>Registration Successful!</h2>");
                out.println("<p>Redirecting to Login page in 4 seconds...</p>");
            } else {
                out.println("<h2 style='color:red;'>Registration Failed!</h2>");
            }
            out.println("</body></html>");

        } catch (Exception e) {
            out.println("<html><body style='text-align:center; padding-top:100px; font-family:Arial;'>");
            out.println("<h3 style='color:red;'>Database Error: " + e.getMessage() + "</h3>");
            out.println("</body></html>");
            e.printStackTrace();
        }
    }
}