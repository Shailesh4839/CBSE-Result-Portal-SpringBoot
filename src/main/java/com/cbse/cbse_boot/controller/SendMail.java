package com.cbse.cbse_boot.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cbse.cbse_boot.model.StudentMarks;
import com.cbse.cbse_boot.repository.StudentMarksRepository;

import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class SendMail {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private StudentMarksRepository studentMarksRepo;

    @Value("${spring.mail.username}")
    private String senderEmail;

    @PostMapping("/SendMail")
    public void sendEmailResult(
            @RequestParam("to_email") String to,
            @RequestParam("rollNo") String roll,
            HttpServletRequest req, 
            HttpServletResponse res) throws ServletException, IOException {

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();

        try {
            Optional<StudentMarks> optionalStudent = studentMarksRepo.findById(roll);

            if (optionalStudent.isPresent()) {
                StudentMarks student = optionalStudent.get();

                int eng = student.getEnglish();
                int mat = student.getMaths();
                int hin = student.getHindi();
                int art = student.getArts();
                int total = eng + mat + hin + art;
                MimeMessage message = mailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

                helper.setFrom(senderEmail);
                helper.setTo(to);
                helper.setSubject("CBSE Result 2026 - Roll No: " + student.getRoll());
                String bodyText = "Dear " + student.getName() + ",\n\nYour CBSE Result has been attached as an Excel file.\nRoll No: " 
                        + student.getRoll() + "\nTotal: " + total + "/400";
                helper.setText(bodyText);
                String csvHeader = "ROLL\tNAME\tENGLISH\tMATHS\tHINDI\tARTS\tTOTAL\tSTATUS\n";
                String csvRow = student.getRoll() + "\t" + 
                                student.getName() + "\t" + 
                                eng + "\t" + 
                                mat + "\t" + 
                                hin + "\t" + 
                                art + "\t" + 
                                total + "\t" + 
                               (total >= 132 ? "PASS" : "FAIL");

                String csvFinal = csvHeader + csvRow;
                ByteArrayResource attachment = new ByteArrayResource(csvFinal.getBytes("UTF-8"));

                helper.addAttachment("Result_Roll_" + student.getRoll() + ".xls", attachment);
                mailSender.send(message);
                out.println("<html><head><style>");
                out.println("body { font-family: Arial; text-align: center; padding-top: 50px; background: #f4f4f4; }");
                out.println(".card { background: white; padding: 30px; display: inline-block; border-radius: 10px; box-shadow: 0 4px 10px rgba(0,0,0,0.1); }");
                out.println("h2 { color: #28a745; }");
                out.println("</style></head><body>");
                out.println("<div class='card'>");
                out.println("<h2>&#10004; Mail Sent Successfully!</h2>");
                out.println("<p>Excel Marks Sheet has been sent to <b>" + to + "</b></p>");
                out.println("<br><a href='index.html' style='color: #003366; font-weight: bold; text-decoration: none;'>&#8592; Back to Home</a>");
                out.println("</div></body></html>");

            } else {
                out.println("<h3 style='color:red;'>Student Record Not Found for Roll No: " + roll + "</h3>");
            }

        } catch (Exception e) {
            out.println("<h3 style='color:red;'>SMTP Error: " + e.getMessage() + "</h3>");
            e.printStackTrace();
        }
    }
}