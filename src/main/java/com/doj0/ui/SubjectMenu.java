package com.doj0.ui;

import java.util.List;
import java.util.Scanner;

import com.doj0.model.Subject;
import com.doj0.service.GradeBook;
import com.doj0.service.SubjectService;

public class SubjectMenu {

    private GradeBook gradeBook;
    private SubjectService subjectService;
    private Scanner scanner;

    public SubjectMenu(
        GradeBook gradeBook, 
        SubjectService subjectService, 
        Scanner scanner
    ) {
        this.gradeBook = gradeBook;
        this.subjectService = subjectService;
        this.scanner = scanner;
    }

    public void display() {
        boolean inMenu = true; 

        while (inMenu) {
            System.out.println("""
            ========== SUBJECT MANAGEMENT ==========

                1. Add Subject
                2. View All Subjects
                3. Search Subject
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
                case 1 -> handleAddSubject();
                case 2 -> handleViewAllSubjects();
                case 3 -> handleSearchSubject();
                case 4 -> inMenu = false;
                default -> System.out.println("Invalid choice. Choose from 1-4");
            }
        }
    }
    
    public void handleAddSubject() {
        try {
            System.out.print("Enter subject name: ");
            String name = scanner.nextLine();
            System.out.print("Enter description (optional): ");
            String description = scanner.nextLine();

            Subject newSubject = gradeBook.addSubject(name, description);

            System.out.println("\n===================================");
            System.out.println(" Subject Registration Successful!");
            System.out.println("===================================");
            System.out.println();
            System.out.printf("  Subject Code:    %s%n", newSubject.getCode());
            System.out.printf("  Subject Name:    %s%n", newSubject.getName());
            System.out.printf("  Description:     %s%n", newSubject.getDescription());
            System.out.println();
            System.out.println("===================================\n");
        } 
        catch (Exception e) {
            System.out.println(e.getMessage() + "\n");
        }
    }

    public void handleViewAllSubjects() {
        List<Subject> subjects = subjectService.getSubjects();

        if (subjects.size() == 0) {
            System.out.println("\nNo subject have yet to be registered\n");
            return;
        }

        System.out.println("\n===================================");
        System.out.println("          Subject List");
        System.out.println("===================================");
        System.out.println();

        for (Subject subject : subjects) {
            System.out.println();
            System.out.printf("  Subject Code:    %s%n", subject.getCode());
            System.out.printf("  Subject Name:    %s%n", subject.getName());
            System.out.printf("  Description:     %s%n", subject.getDescription());
            System.out.println();
        }

        System.out.println();
        System.out.println("===================================\n");
    }

    public void handleSearchSubject() {
        try {
            Subject subject;

            while (true) {
                System.out.print("Enter subject code: ");
        
                if (!scanner.hasNextLine()) {
                    System.out.println("\nEnter a valid string\n");
                    continue;    
                }

                subject = subjectService.findSubject(scanner.nextLine());
                break;
            }

            System.out.println("\n===================================");
            System.out.println("          Subject Details");
            System.out.println("===================================");
            System.out.println();
            System.out.printf("  Subject Code:    %s%n", subject.getCode());
            System.out.printf("  Subject Name:    %s%n", subject.getName());
            System.out.printf("  Description:     %s%n", subject.getDescription());
            System.out.println();
            System.out.println("===================================\n");

        } 
        catch (Exception e) {
            System.out.println(e.getMessage() + "\n");    
        }
    }
}
