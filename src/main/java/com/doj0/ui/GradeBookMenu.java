package com.doj0.ui;

import java.util.Scanner;

import com.doj0.service.GradeBook;

public class GradeBookMenu {

    private GradeBook gradeBook; 
    private Scanner scanner;
    
    public GradeBookMenu(GradeBook gradeBook) {
        this.gradeBook = gradeBook;
        scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("Test");
    }
}
