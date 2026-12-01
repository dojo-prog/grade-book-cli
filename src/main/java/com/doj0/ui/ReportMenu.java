package com.doj0.ui;

import java.util.Scanner;

public class ReportMenu {

    private Scanner scanner;

    public ReportMenu(Scanner scanner) {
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
                4. Generate Subject Summary
                5. Back to Main Menu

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
                case 5 -> inMenu = false;
                default -> System.out.println("Invalid choice. Choose from 1-5");
            }
        }
    }
}
