package com.doj0.ui;

import java.util.Scanner;

import com.doj0.service.GradeBook;
import com.doj0.service.GradeCalculator;

public class GradeBookMenu {

    private GradeBook gradeBook; 
    private GradeCalculator gradeCalculator; 
    private Scanner scanner;

    private StudentMenu studentMenu; 
    private SubjectMenu subjectMenu;
    private GradeMenu gradeMenu;
    private ReportMenu reportMenu;

    public GradeBookMenu(
        GradeBook gradeBook, 
        Scanner scanner,
        StudentMenu studentMenu,
        SubjectMenu subjectMenu,
        GradeMenu gradeMenu, 
        ReportMenu reportMenu
    ) {
        this.gradeBook = gradeBook;
        this.scanner = scanner;
        gradeCalculator = new GradeCalculator();

        this.studentMenu = studentMenu;
        this.subjectMenu = subjectMenu;
        this.gradeMenu = gradeMenu;
        this.reportMenu = reportMenu;
    }

    public void start() {
        boolean running = true;

        while (running) {
            displayMainMenu();

            System.out.print("Enter choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> studentMenu.display();
                case 2 -> subjectMenu.display();
                case 3 -> gradeMenu.display();
                case 4 -> reportMenu.display();
                case 5 -> {
                    running = false;
                    System.out.println("\nThank you for using Dojo Gradebook!\n");
                }
                default -> {
                    System.out.println("Invalid choice. Choose from 1-5");
                }
            }

        }
    }

    public void displayMainMenu() {
        System.out.println("""

        ======================================================
                      DOJO GRADEBOOK SYSTEM
              Student Academic Records Management           
        ======================================================
        
         Main Menu:

          1. Student Management
          2. Subject Management
          3. Grade Management
          4. Reports & Statistics
          5. Exit

        ======================================================
        
        """);
    }
}
