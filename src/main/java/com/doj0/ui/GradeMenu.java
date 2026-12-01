package com.doj0.ui;

import java.util.Scanner;

public class GradeMenu {

    private Scanner scanner;

    public GradeMenu(Scanner scanner) {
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
            
            switch (choice) {
                case 4 -> inMenu = false;
                default -> System.out.println("Invalid choice. Choose from 1-4");
            }
        }
    }
}
