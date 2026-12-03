package com.cbse.cbse_boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cbse.cbse_boot.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, String> {
    Student findByUserIdAndPassword(String userId, String password);
    
}