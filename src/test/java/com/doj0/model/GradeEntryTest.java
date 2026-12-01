package com.doj0.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class GradeEntryTest {

    @Test 
    public void shouldCreateGradeEntry() {
        GradeEntry ge = new GradeEntry(
            "STU-2026-00001", 
            "SUB-MAT-00001", 
            90.2
        );

        assertNotNull(ge);
        assertEquals("STU-2026-00001", ge.getStudentNumber());
        assertEquals("SUB-MAT-00001", ge.getSubjectCode());
        assertEquals(90.2, ge.getGrade());
    }

    @Test
    public void shouldUpdateGrade() {
        GradeEntry ge = new GradeEntry(
            "STU-2026-00001", 
            "SUB-MAT-00001", 
            90.2
        );

        assertEquals(90.2, ge.getGrade());

        ge.setGrade(89.5);

        assertEquals(89.5, ge.getGrade());
    }
}
