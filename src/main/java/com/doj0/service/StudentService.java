package com.doj0.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.doj0.exception.DuplicateStudentException;
import com.doj0.model.Student;

public class StudentService {
    private Map<String, Student> students;

    public StudentService() {
        students = new HashMap<>();
    }

    public Student findStudent(String studentNumber) {
        return students.get(studentNumber);
    }

    public Student createStudent(String name) {
        boolean exists = students.values().stream()
            .anyMatch(s -> s.getName().equals(name));

        if (exists) {
            throw new DuplicateStudentException(
                "Student named " + name + " already exists in the records"
            );
        }

        String studentNumber = generateStudentNumber();

        Student newStudent = new Student(studentNumber, name);
        students.put(studentNumber, newStudent);

        return newStudent;
    }

    // Getters

    public List<Student> getStudents() {
        return List.copyOf(students.values());
    } 

    // Helpers

    private String generateStudentNumber() {
        long stuCount = students.values().stream().count();
        String padded = String.format("%05d", stuCount);

        return "STU-" + LocalDateTime.now().getYear() + "-" + padded; 
    }
}
