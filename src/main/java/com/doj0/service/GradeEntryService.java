package com.doj0.service;

import java.util.ArrayList;
import java.util.List;

import com.doj0.model.GradeEntry;

public class GradeEntryService {

    private StudentService studentService;
    private SubjectService subjectService;

    private List<GradeEntry> gradeEntries; 

    public GradeEntryService(
        StudentService studentService, 
        SubjectService subjectService
    ) {
        this.studentService = studentService;
        this.subjectService = subjectService;
        gradeEntries = new ArrayList<>();
    } 

    public GradeEntry findGradeEntry() {
        return null; 
    }

    public void createGradeEntry() {}

    // Getters

    public List<GradeEntry> getGradeEntries() {
        return gradeEntries;
    }
}
