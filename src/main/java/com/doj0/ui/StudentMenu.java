package com.doj0.ui;

import java.util.List;
import java.util.Scanner;

import com.doj0.exception.DuplicateStudentException;
import com.doj0.exception.StudentNotFoundException;
import com.doj0.model.Student;
import com.doj0.service.GradeBook;
import com.doj0.service.StudentService;

public class StudentMenu {

    private GradeBook gradeBook;
    private StudentService studentService; 
    private Scanner scanner;

    public StudentMenu(
        GradeBook gradeBook, 
        StudentService studentService, 
        Scanner scanner
    ) {
        this.gradeBook = gradeBook;
        this.studentService = studentService;
        this.scanner = scanner;
    }

    public void display() {
        boolean inMenu = true; 

        while (inMenu) {
            System.out.println("""
            ========== STUDENT MANAGEMENT ==========

                1. Register Student
                2. View All Students
                3. Search Student
                4. Back to Main Menu
            
            ========================================
            """);

            System.out.print("Enter choice: ");
    
                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid number");
                    scanner.nextLine();
                    continue;
                }
    
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> handleStudentRegistration();
                case 2 -> handleViewAllStudents();
                case 3 -> handleSearchStudent();
                case 4 -> inMenu = false;
                default -> System.out.println("Invalid choice. Choose from 1-4");
            }
        }
    }

    public void handleStudentRegistration() {
        try {

            while (true) {
                System.out.print("Enter student name: ");
                
                if (!scanner.hasNextLine()) {
                    System.out.println("\nPlease enter a valid name\n");
                    continue;
                }
    
                Student newStudent = gradeBook.registerStudent(scanner.nextLine());

                System.out.println("\n===================================");
                System.out.println(" Student Registration Successful!");
                System.out.println("===================================");
                System.out.println();
                System.out.printf("  Student Number:   %s%n", newStudent.getStudentNumber());
                System.out.printf("  Student Name:     %s%n", newStudent.getName());
                System.out.println();
                System.out.println("===================================\n");

                break;
            }

        } 
        catch (DuplicateStudentException e) {
            System.out.println(e.getMessage() + "\n");    
        }
    }

    public void handleViewAllStudents() {
        List<Student> students = studentService.getAllStudents();

        if (students.size() == 0) {
            System.out.println("\nNo student have yet to be registered\n");
            return;
        }

        System.out.println("\n===================================");
        System.out.println("          Students List");
        System.out.println("===================================");
        System.out.println();

        for (Student student : students) {
            System.out.println();
            System.out.printf("  Student Number:   %s%n", student.getStudentNumber());
            System.out.printf("  Student Name:     %s%n", student.getName());
            System.out.println();
        }

        System.out.println();
        System.out.println("===================================\n");
    }

    public void handleSearchStudent() {
        try {
            Student student;

            while (true) {
                System.out.print("Enter student number: ");
        
                if (!scanner.hasNextLine()) {
                    System.out.println("\nEnter a valid string\n");
                    continue;    
                }

                student = studentService.findStudent(scanner.nextLine());
                break;
            }

            System.out.println("\n===================================");
            System.out.println("          Student Details");
            System.out.println("===================================");
            System.out.println();
            System.out.printf("  Student Number:   %s%n", student.getStudentNumber());
            System.out.printf("  Student Name:     %s%n", student.getName());
            System.out.println();
            System.out.println("===================================\n");

        } 
        catch (StudentNotFoundException e) {
            System.out.println(e.getMessage() + "\n");    
        }
    }
}
