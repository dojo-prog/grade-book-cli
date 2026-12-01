package com.doj0.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.doj0.exception.DuplicateSubjectException;
import com.doj0.exception.SubjectNotFoundException;
import com.doj0.model.Subject;

public class SubjectServiceTest {

    private SubjectService subjectService;

    @BeforeEach 
    void setup() {
        this.subjectService = new SubjectService();
    }

    @Test 
    public void shouldCreateSubject() {
        Subject subject1 = subjectService.createSubject("Math", "");
        Subject subject2 = subjectService.createSubject("Science", "All is good");

        assertNotNull(subject1);
        assertEquals("Math", subject1.getName());
        assertEquals(null, subject1.getDescription());

        assertNotNull(subject2);
        assertEquals("Science", subject2.getName());
        assertEquals("All is good", subject2.getDescription());
    }

    @Test 
    public void shouldReturnAllSubjects() {
        Subject subject1 = subjectService.createSubject("Math", "");
        Subject subject2 = subjectService.createSubject("Science", "All is good");

        List<Subject> subjects = subjectService.getSubjects();

        assertNotNull(subjects);
        assertEquals(false, subjects.isEmpty());
        assertEquals(2, subjects.size());
        assertEquals(subject2, subjects.get(0));
        assertEquals(subject1, subjects.get(1));
        assertThrows(
            IndexOutOfBoundsException.class, 
            () -> subjects.get(3)
        );
    }

    @Test 
    public void shouldFindSubjectByCode() {
        Subject subject1 = subjectService.createSubject("Math", "");

        assertEquals(
            subject1, 
            subjectService.findSubject(subject1.getCode())
        );
    }

    @Test 
    public void shouldRejectDuplicateName() {
        subjectService.createSubject("Math", "");

        assertThrows(
            DuplicateSubjectException.class,
            () -> subjectService.createSubject("Math", "Yoyoyo")
        );
    }

    @Test
    public void shouldThrowNotFound() {
        assertThrows(
            SubjectNotFoundException.class, 
            () -> subjectService.findSubject("SampleCode")
        );
    }
}
