package com.doj0.application;

import java.util.Scanner;

import com.doj0.service.GradeBook;
import com.doj0.ui.GradeBookMenu;
import com.doj0.ui.GradeMenu;
import com.doj0.ui.ReportMenu;
import com.doj0.ui.StudentMenu;
import com.doj0.ui.SubjectMenu;

public class GradeBookApplication {

    public void start() {
        Scanner scanner = new Scanner(System.in);
        GradeBook gradeBook = new GradeBook();
        
        StudentMenu studentMenu = new StudentMenu(scanner); 
        SubjectMenu subjectMenu = new SubjectMenu(scanner);
        GradeMenu gradeMenu = new GradeMenu(scanner);
        ReportMenu reportMenu = new ReportMenu(scanner);
        
        GradeBookMenu menu = new GradeBookMenu(
            gradeBook, 
            scanner,
            studentMenu,
            subjectMenu,
            gradeMenu,
            reportMenu 
        );

        menu.start();

        scanner.close();
    }
}
