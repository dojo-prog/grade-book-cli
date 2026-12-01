package com.doj0.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.doj0.exception.DuplicateStudentException;
import com.doj0.model.Student;

public class StudentServiceTest {

    private StudentService studentService;

    @BeforeEach 
    void setup() {
        this.studentService = new StudentService();
    }

    @Test 
    public void shouldRegisterStudent() {
        
        Student student = studentService.createStudent("Dojo Prog"); 

        List<Student> students = studentService.getAllStudents();

        assertEquals(false, students.isEmpty());
        assertEquals("Dojo Prog", student.getName());
        assertEquals(student, students.get(0));
    }

    @Test
    public void shouldGenerateUniqueStudentNumber() {
        Student student1 = studentService.createStudent("Dojo Prog"); 
        Student student2 = studentService.createStudent("Prog Dojo");
        
        assertNotEquals(
            student1.getStudentNumber(), 
            student2.getStudentNumber()
        );
    }

    @Test 
    public void shouldFindStudentByStudentNumber() {
        Student student1 = studentService.createStudent("Dojo Prog"); 

        assertEquals(
            student1, 
            studentService.findStudent(student1.getStudentNumber())
        );
    }

    @Test
    public void shouldReturnAllStudents() {
        Student student1 = studentService.createStudent("Dojo Prog"); 
        Student student2 = studentService.createStudent("Prog Dojo");

        List<Student> students = studentService.getAllStudents();

        assertEquals(2, students.size());
        assertEquals(students.get(0), student2);
        assertEquals(students.get(1), student1);
        assertThrows(
            IndexOutOfBoundsException.class,
            () -> students.get(3)
        );
    }

    @Test 
    public void shouldRejectExistingName() {
        studentService.createStudent("Dojo Prog");

        assertThrows(
            DuplicateStudentException.class, 
            () -> studentService.createStudent("Dojo Prog")
        );
    }
}
