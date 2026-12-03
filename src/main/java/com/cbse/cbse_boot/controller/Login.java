package com.cbse.cbse_boot.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cbse.cbse_boot.model.Student;
import com.cbse.cbse_boot.repository.StudentRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class Login {

    @Autowired
    private StudentRepository studentRepo;

    @PostMapping("/Login")
    public void processLogin(
            @RequestParam("userid") String uid,
            @RequestParam("pass") String pass,
            HttpServletRequest req, 
            HttpServletResponse res) throws ServletException, IOException {

        Student student = studentRepo.findByUserIdAndPassword(uid, pass);

        if (student != null) {
            HttpSession session = req.getSession();
            session.setAttribute("loggedInUser", student.getUserId());
            res.sendRedirect("index.html");
        } else {
            req.getRequestDispatcher("/err").forward(req, res);
        }
    }
}