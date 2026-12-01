package com.doj0.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import com.doj0.exception.DuplicateGradeEntryException;
import com.doj0.exception.GradeEntryNotFoundException;
import com.doj0.exception.StudentNotFoundException;
import com.doj0.exception.SubjectNotFoundException;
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

    public GradeEntry findGradeEntry(String studentNumber, String subjectCode) {
        boolean studentExists = studentService.getStudents().stream()
            .anyMatch(s -> s.getStudentNumber().equals(studentNumber));
            
        if (!studentExists) {
            throw new StudentNotFoundException(
                "This student does not exists in the records"
            );
        }

        boolean subjectExists = subjectService.getSubjects().stream()
            .anyMatch(s -> s.getCode().equals(subjectCode));

        if (!subjectExists) {
            throw new SubjectNotFoundException(
                "This subject does not exists in the records"
            );
        }

        GradeEntry gradeEntry = gradeEntries.stream()
            .filter(ge -> 
                ge.getStudentNumber().equals(studentNumber) && 
                ge.getSubjectCode().equals(subjectCode)
            )
            .findFirst()
            .orElseThrow(() ->
                new GradeEntryNotFoundException(
                    "No grade entry currently exists between this student and subject"
                )
            );

        return gradeEntry;
    }

    public GradeEntry createGradeEntry(
        String studentNumber, 
        String subjectCode, 
        double grade
    ) {
        boolean existing = gradeEntries.stream()
            .anyMatch(ge -> 
                ge.getStudentNumber().equals(studentNumber) && 
                ge.getSubjectCode().equals(subjectCode)
            );
    
        if (existing) {
            throw new DuplicateGradeEntryException(
                "This grade entry already exists"
            );
        }

        studentService.findStudent(studentNumber);
        subjectService.findSubject(subjectCode);

        double roundedGrade = BigDecimal.valueOf(grade)
            .setScale(1, RoundingMode.HALF_UP)
            .doubleValue();
            
        GradeEntry newGE = new GradeEntry(
            studentNumber, 
            subjectCode, 
            roundedGrade
        );
        gradeEntries.add(newGE);

        return newGE;
    }

    public GradeEntry updateGradeEntry(
        String studentNumber, 
        String subjectCode, 
        double grade
    ) {
        GradeEntry gradeEntry = findGradeEntry(studentNumber, subjectCode);

        double roundedGrade = BigDecimal.valueOf(grade)
            .setScale(1, RoundingMode.HALF_UP)
            .doubleValue();

        gradeEntry.setGrade(roundedGrade);

        return gradeEntry;
    }

    // Getters

    public List<GradeEntry> getGradeEntries() {
        return gradeEntries;
    }
}
