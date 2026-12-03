package com.cbse.cbse_boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cbse.cbse_boot.model.StudentMarks;

@Repository
public interface StudentMarksRepository extends JpaRepository<StudentMarks, String> {
}