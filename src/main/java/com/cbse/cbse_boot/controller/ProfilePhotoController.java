package com.cbse.cbse_boot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.cbse.cbse_boot.model.Student;
import com.cbse.cbse_boot.repository.StudentRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class ProfilePhotoController {

    @Autowired
    private StudentRepository studentRepo;

    @GetMapping("/getProfilePhoto")
    public ResponseEntity<byte[]> getProfilePhoto(HttpSession session) {
        String userId = (String) session.getAttribute("loggedInUser");

        if (userId != null) {
            Student student = studentRepo.findById(userId).orElse(null);

            if (student != null && student.getPhotoData() != null && student.getPhotoData().length > 0) {
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.IMAGE_JPEG);
                return new ResponseEntity<>(student.getPhotoData(), headers, HttpStatus.OK);
            }
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}