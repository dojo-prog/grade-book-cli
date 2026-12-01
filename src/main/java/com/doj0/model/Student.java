package com.doj0.model;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String studentNumber;
    private String name; 
    private List<GradeEntry> grades; 

    public Student(String studentNumber, String name) {
        this.studentNumber = studentNumber;
        this.name = name; 
        this.grades = new ArrayList<>();
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public String getName() {
        return name;
    }

    public List<GradeEntry> getGrades() {
        return grades;
    }

}
