package com.cbse.cbse_boot.model;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_marks")
public class StudentMarks {

    @Id
    @Column(name = "roll")
    private String roll;

    @Column(name = "name")
    private String name;

    @Column(name = "class")
    private String studentClass;

    @Column(name = "dob")
    private LocalDate dob;

    @Column(name = "english")
    private int english;

    @Column(name = "maths")
    private int maths;

    @Column(name = "hindi")
    private int hindi;

    @Column(name = "arts")
    private int arts;

    public StudentMarks() {}

    public StudentMarks(String roll, String name, String studentClass, LocalDate dob, int english, int maths, int hindi, int arts) {
        this.roll = roll;
        this.name = name;
        this.studentClass = studentClass;
        this.dob = dob;
        this.english = english;
        this.maths = maths;
        this.hindi = hindi;
        this.arts = arts;
    }

    public String getRoll() { return roll; }
    public void setRoll(String roll) { this.roll = roll; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getStudentClass() { return studentClass; }
    public void setStudentClass(String studentClass) { this.studentClass = studentClass; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }

    public int getEnglish() { return english; }
    public void setEnglish(int english) { this.english = english; }

    public int getMaths() { return maths; }
    public void setMaths(int maths) { this.maths = maths; }

    public int getHindi() { return hindi; }
    public void setHindi(int hindi) { this.hindi = hindi; }

    public int getArts() { return arts; }
    public void setArts(int arts) { this.arts = arts; }
}