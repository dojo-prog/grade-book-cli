package com.doj0.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.doj0.model.GradeEntry;
import com.doj0.model.Student;
import com.doj0.model.Subject;

public class GradeBook {

    private StudentService studentService;
    private SubjectService subjectService;
    private GradeEntryService gradeEntryService;
    private GradeCalculator gradeCalculator;

    public GradeBook(
        StudentService studentService,
        SubjectService subjectService,
        GradeEntryService gradeEntryService,
        GradeCalculator gradeCalculator
    ) {
        this.studentService = studentService;
        this.subjectService = subjectService; 
        this.gradeEntryService = gradeEntryService;
        this.gradeCalculator = gradeCalculator;
    }

    public Student registerStudent(String studentName) {
        return studentService.createStudent(studentName);
    };

    public Subject addSubject(String subjectName, String description) {
        return subjectService.createSubject(subjectName, description);
    };

    public GradeEntry recordGrade(
        String studentNumber, 
        String subjectCode, 
        double grade
    ) {
        GradeEntry newGe = gradeEntryService.createGradeEntry(
            studentNumber, 
            subjectCode, 
            grade
        );

        Student student = studentService.findStudent(studentNumber);
        student.getGrades().add(newGe);

        return newGe;
    };

    public GradeEntry updateGrade(
        String studentNumber, 
        String subjectCode, 
        double newGrade
    ) {
        return gradeEntryService.updateGradeEntry(
            studentNumber, 
            subjectCode, 
            newGrade
        );
    };

    public List<GradeEntry> getStudentGrades(String studentNumber) {
        Student student = studentService.findStudent(studentNumber);
        return student.getGrades();
    };

    public Map<String, Double> getStudentAverages() {
        
        Map<String, Double> studentAverages = new HashMap<>();

        for (Student student : studentService.getAllStudents()) {
            studentAverages.put(
                student.getStudentNumber(), 
                gradeCalculator.calculateAverage(student.getGrades())
            );
        }

        return studentAverages;
    };

    public List<Student> getStudentRankings() {
        return gradeCalculator.rankStudents(
            studentService.getAllStudents()
        );
    };

}
