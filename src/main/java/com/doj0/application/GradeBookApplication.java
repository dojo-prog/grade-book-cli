package com.doj0.application;

import java.util.Scanner;

import com.doj0.service.GradeBook;
import com.doj0.service.GradeCalculator;
import com.doj0.service.GradeEntryService;
import com.doj0.service.StudentService;
import com.doj0.service.SubjectService;
import com.doj0.ui.GradeBookMenu;
import com.doj0.ui.GradeMenu;
import com.doj0.ui.ReportMenu;
import com.doj0.ui.StudentMenu;
import com.doj0.ui.SubjectMenu;

public class GradeBookApplication {

    public void start() {
        Scanner scanner = new Scanner(System.in);

        StudentService studentService = new StudentService();
        SubjectService subjectService = new SubjectService();
        GradeEntryService gradeEntryService = new GradeEntryService(studentService, subjectService);

        GradeCalculator gradeCalculator = new GradeCalculator();
        GradeBook gradeBook = new GradeBook(
            studentService, 
            subjectService, 
            gradeEntryService,
            gradeCalculator
        );
        
        StudentMenu studentMenu = new StudentMenu(gradeBook, studentService, scanner); 
        SubjectMenu subjectMenu = new SubjectMenu(gradeBook, subjectService, scanner);
        GradeMenu gradeMenu = new GradeMenu(
            gradeBook, 
            gradeEntryService, 
            studentService, 
            scanner
        );
        ReportMenu reportMenu = new ReportMenu(
            gradeBook, 
            gradeCalculator,
            studentService,
            gradeEntryService, 
            scanner
        );
        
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
