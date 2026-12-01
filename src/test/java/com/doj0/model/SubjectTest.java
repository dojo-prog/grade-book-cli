package com.doj0.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class SubjectTest {

    @Test 
    public void shouldCreateSubject() {
        Subject subject = new Subject("SUB-MAT-00001", "Math");

        assertNotNull(subject);
        assertEquals("SUB-MAT-00001", subject.getCode());
        assertEquals("Math", subject.getName());
    }
}
