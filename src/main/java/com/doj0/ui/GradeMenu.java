package com.doj0.ui;

import java.util.List;
import java.util.Scanner;

import com.doj0.model.GradeEntry;
import com.doj0.model.Student;
import com.doj0.service.GradeBook;
import com.doj0.service.GradeEntryService;
import com.doj0.service.StudentService;

public class GradeMenu {

    private GradeBook gradeBook;
    private GradeEntryService gradeEntryService;
    private StudentService studentService;
    private Scanner scanner;

    public GradeMenu( 
        GradeBook gradeBook,
        GradeEntryService gradeEntryService,
        StudentService studentService,
        Scanner scanner
    ) {
        this.gradeBook = gradeBook;
        this.gradeEntryService = gradeEntryService;
        this.studentService = studentService;
        this.scanner = scanner;
    }

    public void display() {
        boolean inMenu = true; 

        while (inMenu) {
            System.out.println("""
            ========== GRADE MANAGEMENT ==========

                1. Record Grade
                2. Update Grade
                3. View Student Grades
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
                case 1 -> handleRecordGrade();
                case 2 -> handleUpdateGrade();
                case 3 -> handleViewStudentGrades();
                case 4 -> inMenu = false;
                default -> System.out.println("Invalid choice. Choose from 1-4");
            }
        }
    }

    public void handleRecordGrade() {
        try { 
            double grade; 
            
            System.out.print("Enter student number: ");
            String studentNumber = scanner.nextLine();

            System.out.print("Enter subject code: ");
            String subjectCode = scanner.nextLine();
            
            while (true) {
                System.out.print("Enter grade: ");
                
                if (!scanner.hasNextDouble()) {
                    System.out.println("\nEnter a valid grade (numeric value)\n");
                    continue;
                }

                grade = scanner.nextDouble();
                scanner.nextLine();

                break;
            }

            GradeEntry ge = gradeBook.recordGrade(
                studentNumber, 
                subjectCode, 
                grade
            );

            System.out.println("\n===================================");
            System.out.println("  Grade Entry Added Successfully!");
            System.out.println("===================================");
            System.out.println();
            System.out.printf("  Student Number:  %s%n", ge.getStudentNumber());
            System.out.printf("  Subject Code:    %s%n", ge.getSubjectCode());
            System.out.printf("  Grade:           %s%n", ge.getGrade());
            System.out.println();
            System.out.println("===================================\n");

        } catch (Exception e) {
            System.out.println("\n" + e.getMessage() + "\n");
        }
    }

    public void handleUpdateGrade() {
        try { 
            double grade; 
            
            System.out.print("Enter student number: ");
            String studentNumber = scanner.nextLine();

            System.out.print("Enter subject code: ");
            String subjectCode = scanner.nextLine();
            
            while (true) {
                System.out.print("Enter new grade: ");
                
                if (!scanner.hasNextDouble()) {
                    System.out.println("\nEnter a valid grade (numeric value)\n");
                    continue;
                }

                grade = scanner.nextDouble();
                scanner.nextLine();

                break;
            }

            GradeEntry ge = gradeBook.updateGrade(
                studentNumber, 
                subjectCode, 
                grade
            );

            System.out.println("\n===================================");
            System.out.println("  Grade Entry Updated Successfully!");
            System.out.println("===================================");
            System.out.println();
            System.out.printf("  Student Number:  %s%n", ge.getStudentNumber());
            System.out.printf("  Subject Code:    %s%n", ge.getSubjectCode());
            System.out.printf("  New Grade:       %s%n", ge.getGrade());
            System.out.println();
            System.out.println("===================================\n");

        } catch (Exception e) {
            System.out.println("\n" + e.getMessage() + "\n");
        }
    }

    public void handleViewStudentGrades() {
        try {
            System.out.print("Enter student number: ");
            String studentNumber = scanner.nextLine().trim();

            Student student = studentService.findStudent(studentNumber);
            List<GradeEntry> stuGrades = student.getGrades();

            if (stuGrades.size() == 0) {
                System.out.println("\nEmpty List: This student has yet to be graded\n");
                return;
            }

            System.out.println("\n===================================");
            System.out.println("          Student Grades");
            System.out.println("===================================");
            System.out.println();
            System.out.println("Student #: " + studentNumber);

            for (GradeEntry ge : stuGrades) {
                System.out.println();
                System.out.printf("  Subject Code:   %s%n", ge.getSubjectCode());
                System.out.printf("  Grade:          %s%n", ge.getGrade());
                System.out.println();
            }

            System.out.println();
            System.out.println("===================================\n");

        } 
        catch (Exception e) {
            System.out.println("\n" + e.getMessage() + "\n");
        }
    }
}
