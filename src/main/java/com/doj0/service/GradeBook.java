package com.doj0.service;

import java.util.List;

import com.doj0.model.GradeEntry;
import com.doj0.model.Student;
import com.doj0.model.Subject;

public class GradeBook {

    private StudentService studentService;
    private SubjectService subjectService;
    private GradeEntryService gradeEntryService;

    public GradeBook() {
        studentService = new StudentService();
        subjectService = new SubjectService(); 
        gradeEntryService = new GradeEntryService(
            studentService, 
            subjectService
        );
    }

    public Student registerStudent() {
        return null;
    };

    public Subject addSubject() {
        return null;
    };

    public GradeEntry recordGrade() {
        return null;
    };

    public GradeEntry updateGrade() {
        return null;
    };

    public List<GradeEntry> getStudentGrades() {
        return null;
    };

    public void getStudentAverages() {};

    public void getStudentRankings() {};


}
