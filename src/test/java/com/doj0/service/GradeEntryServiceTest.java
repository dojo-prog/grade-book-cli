package com.doj0.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.doj0.exception.DuplicateGradeEntryException;
import com.doj0.exception.StudentNotFoundException;
import com.doj0.exception.SubjectNotFoundException;
import com.doj0.model.GradeEntry;
import com.doj0.model.Student;
import com.doj0.model.Subject;

public class GradeEntryServiceTest {

    private GradeEntryService gradeEntryService;
    private StudentService studentService;
    private SubjectService subjectService; 

    @BeforeEach 
    void setup() {
        this.studentService = new StudentService();
        this.subjectService = new SubjectService();
        this.gradeEntryService = new GradeEntryService(
            studentService, 
            subjectService
        );
    }

    @Test 
    public void shouldCreateGradeEntry() {
        Student student = studentService.createStudent("Dojo Prog");
        Subject subject = subjectService.createSubject("Math", ""); 
    
        GradeEntry ge = gradeEntryService.createGradeEntry(
            student.getStudentNumber(), 
            subject.getCode(),
            90.5
        );

        assertNotNull(ge);
        assertEquals(
            student.getStudentNumber(), 
            ge.getStudentNumber()
        );
        assertEquals(
            subject.getCode(), 
            ge.getSubjectCode()
        );
        assertEquals(90.5, ge.getGrade());
    }

    @Test 
    public void shouldFindEntryByStudentNumberAndSubjectCode() {
        Student student = studentService.createStudent("Dojo Prog");
        Subject subject = subjectService.createSubject("Math", ""); 
    
        GradeEntry ge = gradeEntryService.createGradeEntry(
            student.getStudentNumber(), 
            subject.getCode(),
            90.5
        );

        assertEquals(
            ge, 
            gradeEntryService.findGradeEntry(
                student.getStudentNumber(), 
                subject.getCode()
            )
        );
    }

    @Test 
    public void shouldUpdateGrade() {
        Student student = studentService.createStudent("Dojo Prog");
        Subject subject = subjectService.createSubject("Math", ""); 
    
        GradeEntry ge = gradeEntryService.createGradeEntry(
            student.getStudentNumber(), 
            subject.getCode(),
            90.5
        );

        assertEquals(90.5, ge.getGrade());

        gradeEntryService.updateGradeEntry(
            student.getStudentNumber(), 
            subject.getCode(),
            70.5
        );

        assertEquals(70.5, ge.getGrade());
    }

    @Test 
    public void shouldRejectDuplicateStudentNumberAndSubjectCode() {
        Student student = studentService.createStudent("Dojo Prog");
        Subject subject = subjectService.createSubject("Math", ""); 
    
        gradeEntryService.createGradeEntry(
            student.getStudentNumber(), 
            subject.getCode(),
            90.5
        );

        assertThrows(
            DuplicateGradeEntryException.class,
            () -> gradeEntryService.createGradeEntry(
                student.getStudentNumber(), 
                subject.getCode(),
                90.6
            )  
        );
    }

    @Test
    public void shouldRejectUnregisteredStudent() {
        Subject subject = subjectService.createSubject("Math", ""); 
    
        assertThrows(
            StudentNotFoundException.class, 
            () -> gradeEntryService.createGradeEntry(
                "SampleStudent", 
                subject.getCode(),
                90.5
            )
        );
    }

    @Test 
    public void shouldRejectUnregisteredSubject() {
        Student student = studentService.createStudent("Dojo Prog");

        assertThrows(
            SubjectNotFoundException.class, 
            () -> gradeEntryService.createGradeEntry(
                student.getStudentNumber(), 
                "SampleSubject",
                90.5
            )
        );
    }
}
