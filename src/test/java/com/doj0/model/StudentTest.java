package com.doj0.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class StudentTest {


    @Test 
    public void shouldCreateStudent() {
        Student student = new Student(
            "STU-2026-00001",
            "Dojo Prog"
        );

        assertNotNull(student);
        assertEquals("STU-2026-00001", student.getStudentNumber());
        assertEquals("Dojo Prog", student.getName());
    }

    @Test 
    public void shouldInitializeEmptyGradeEntries() {
        Student student = new Student(
            "STU-2026-00001",
            "Dojo Prog"
        );  

        assertNotNull(student.getGrades());
        assertEquals(true, student.getGrades().isEmpty());
    }

    @Test 
    public void shouldAddGradeEntry() {
        Student student = new Student(
            "STU-2026-00001",
            "Dojo Prog"
        );

        GradeEntry ge = new GradeEntry(
            "00001", 
            "SUB-MAT-00001", 
            90.25
        );

        student.getGrades().add(ge);

        GradeEntry gradeEntry1 = student.getGrades().get(0);

        assertEquals(false, student.getGrades().isEmpty());
        assertEquals("00001", gradeEntry1.getStudentNumber());
        assertEquals("SUB-MAT-00001", gradeEntry1.getSubjectCode());
        assertEquals(90.25, gradeEntry1.getGrade());
    }
}
