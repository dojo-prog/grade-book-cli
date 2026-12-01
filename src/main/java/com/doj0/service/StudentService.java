package com.doj0.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.doj0.model.Student;

public class StudentService {
    private Map<String, Student> students;

    public StudentService() {
        students = new HashMap<>();
    }

    public Student findStudent() {
        return null;
    }

    public void createStudent() {}

    // Getters

    public List<Student> getStudents() {
        return List.copyOf(students.values());
    } 

    // Helpers

    private String generateStudentNumber() {
        return "";
    }
}
