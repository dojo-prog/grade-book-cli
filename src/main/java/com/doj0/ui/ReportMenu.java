package com.doj0.ui;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Map.Entry;

import com.doj0.dto.ClassSummary;
import com.doj0.model.Student;
import com.doj0.service.GradeBook;
import com.doj0.service.GradeCalculator;
import com.doj0.service.GradeEntryService;
import com.doj0.service.StudentService;

public class ReportMenu {

    private GradeBook gradeBook;
    private GradeCalculator gradeCalculator;
    private StudentService studentService;
    private GradeEntryService gradeEntryService;
    private Scanner scanner;

    public ReportMenu(
        GradeBook gradeBook, 
        GradeCalculator gradeCalculator, 
        StudentService studentService, 
        GradeEntryService gradeEntryService,
        Scanner scanner
    ) {
        this.gradeBook = gradeBook;
        this.gradeCalculator = gradeCalculator;
        this.scanner = scanner;
    }

    public void display() {
        boolean inMenu = true; 

        while (inMenu) {
            System.out.println("""
            ========== REPORTS & STATISTICS ==========

                1. View Student Averages
                2. View Student Rankings
                3. Generate Class Summary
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
            
            switch (choice) {
                case 1 -> handleViewStudentAverages();
                case 2 -> handleViewStudentRankings();
                case 3 -> handleGenerateClassSummary();
                case 4 -> inMenu = false;
                default -> System.out.println("Invalid choice. Choose from 1-5");
            }
        }
    }

    public void handleViewStudentAverages() {
        Map<String, Double> averages = gradeBook.getStudentAverages();

        if (averages.isEmpty()) {
            System.out.println("\n No grade entry has been recorded yet\n");
            return;
        }

        System.out.println("\n===================================");
        System.out.println("          Student Grades");
        System.out.println("===================================");
        System.out.println();

        for (Entry<String, Double> entry : averages.entrySet()) {
            System.out.println();
            System.out.printf("Student #: %s -- Avg: %.1f%n", entry.getKey(), entry.getValue());
            System.out.println();    
        }

        System.out.println();
        System.out.println("===================================\n");
    }

    public void handleViewStudentRankings() {
        List<Student> rankings = gradeBook.getStudentRankings();
        
        if (rankings.isEmpty()) {
            System.out.println("\n No grade entry has been recorded yet\n");
            return;
        }

        System.out.println("\n===================================");
        System.out.println("     Student Overall Rankings");
        System.out.println("===================================");
        System.out.println();

        for (int i = 0; i < rankings.size(); i++) {
            Student cur = rankings.get(i);

            System.out.println();
            System.out.printf("%d. %s   %s%n", i+1, cur.getName(), cur.getStudentNumber());
            System.out.println();
        }

        System.out.println();
        System.out.println("===================================\n");
    }

    public void handleGenerateClassSummary() {

        ClassSummary summary = gradeCalculator.generateClassSummary(
            studentService.getStudents(),
            gradeEntryService.getGradeEntries()
        );

        System.out.println("\n========================================");
        System.out.println("          CLASS PERFORMANCE SUMMARY");
        System.out.println("========================================");

        System.out.println("\nCLASS STATISTICS\n");

        System.out.printf("%-22s: %d%n", "Total Students",
                summary.getTotalStudents());

        System.out.printf("%-22s: %d%n", "Total Grade Entries",
                summary.getTotalGradeEntries());

        System.out.printf("%-22s: %.2f%n", "Class Average",
                summary.getClassAverage());

        System.out.printf("%-22s: %.2f%n", "Highest Grade",
                summary.getHighestGrade());

        System.out.printf("%-22s: %.2f%n", "Lowest Grade",
                summary.getLowestGrade());

        System.out.println("\n----------------------------------------");
        System.out.println("              TOP PERFORMERS");
        System.out.println("----------------------------------------");

        System.out.printf("%-8s %-20s %s%n",
                "Rank", "Student Name", "Average");

        System.out.println("----------------------------------------");

        int rank = 1;

        for (Map.Entry<String, Double> entry :
                summary.getTopPerformers().entrySet()) {

            System.out.printf("%-8d %-20s %.2f%n",
                    rank++,
                    entry.getKey(),
                    entry.getValue());
        }

        System.out.println("========================================");
    }
}
