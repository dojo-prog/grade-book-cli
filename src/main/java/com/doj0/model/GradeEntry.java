package com.doj0.model;

public class GradeEntry {
    private String studentNumber; 
    private String subjectCode; 
    private double grade; 

    public GradeEntry(
        String studentNumber, 
        String subjectCode, 
        double grade
    ) {
        this.studentNumber = studentNumber;
        this.subjectCode = subjectCode;
        this.grade = grade; 
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }
}
