package com.doj0.application;

import com.doj0.service.GradeBook;
import com.doj0.ui.GradeBookMenu;

public class GradeBookApplication {

    public void start() {
        GradeBook gradeBook = new GradeBook();
        GradeBookMenu menu = new GradeBookMenu(gradeBook);

        menu.start();
    }
}
