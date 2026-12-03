package com.cbse.cbse_boot.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;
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
public class ExcelServlet {

    @Autowired
    private StudentMarksRepository studentMarksRepo;

    @GetMapping("/excel")
    public void downloadExcel(
            @RequestParam("rollNo") String roll,
            HttpServletRequest req, 
            HttpServletResponse res) throws IOException {

        res.setContentType("application/vnd.ms-excel");
        res.setHeader("Content-Disposition", "attachment; filename=Result_" + roll + ".xls");

        PrintWriter out = res.getWriter();

        try {
            Optional<StudentMarks> optionalStudent = studentMarksRepo.findById(roll);

            if (optionalStudent.isPresent()) {
                StudentMarks student = optionalStudent.get();
                out.println("ROLL\tNAME\tCLASS\tDOB\tENGLISH\tMATHS\tHINDI\tARTS");
                String dob = (student.getDob() != null) 
                        ? student.getDob().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) 
                        : "";
                out.print(student.getRoll() + "\t");
                out.print(student.getName() + "\t");
                out.print(student.getStudentClass() + "\t");
                out.print(dob + "\t");
                out.print(student.getEnglish() + "\t");
                out.print(student.getMaths() + "\t");
                out.print(student.getHindi() + "\t");
                out.print(student.getArts() + "\t");
                out.println();

            } else {
                out.println("No Record Found for Roll No: " + roll);
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error generating Excel file: " + e.getMessage());
        }
    }
}