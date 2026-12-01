package com.doj0.ui;

import java.util.Scanner;

public class SubjectMenu {

    private Scanner scanner;

    public SubjectMenu(Scanner scanner) {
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
            
            switch (choice) {
                case 4 -> inMenu = false;
                default -> System.out.println("Invalid choice. Choose from 1-4");
            }
        }
    } 
}
