package com.doj0.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.doj0.dto.ClassSummary;
import com.doj0.model.GradeEntry;
import com.doj0.model.Student;

public class GradeCalculator {

    public double calculateAverage(List<GradeEntry> grades) {
        if (grades.isEmpty()) {
            throw  new IllegalArgumentException("Empty grades list");
        }

        double total = 0; 

        for (GradeEntry ge : grades) {
            total += ge.getGrade(); 
        }

        return BigDecimal.valueOf(total / grades.size())
            .setScale(1, RoundingMode.HALF_UP)
            .doubleValue();

    }

    public double getHighestGrade(List<GradeEntry> grades) {
        return grades.stream()
            .mapToDouble(GradeEntry::getGrade)
            .max()
            .orElseThrow(() ->
                new IllegalArgumentException("Empty grades list")
            );
    }

    public double getLowestGrade(List<GradeEntry> grades) {
        return grades.stream()
            .mapToDouble(GradeEntry::getGrade)
            .min()
            .orElseThrow(() ->
                new IllegalArgumentException("Empty grades list")
            );
    }

    public double calculateSubjectAverage(List<GradeEntry> grades, String subjectCode) {
        List<GradeEntry> subjectGrades = grades.stream()
            .filter(ge ->
                ge.getSubjectCode().equals(subjectCode)   
            )
            .toList();
        
        return calculateAverage(subjectGrades);
    }

    public List<Student> rankStudents(List<Student> students) {
        return students.stream()
            .sorted((a, b) -> 
                Double.compare(
                    calculateAverage(b.getGrades()),
                    calculateAverage(a.getGrades())
                )
            )
            .toList();
    }

    public ClassSummary  generateClassSummary(
        List<Student> students, 
        List<GradeEntry> grades
    ) {
        Map<String, Double> topPerformers = new LinkedHashMap<>();
        List<Student> rankedList = rankStudents(students);

        int topCount = Math.min(3, rankedList.size());

        for (int i = 0; i < topCount; i++) {
            Student curStudent = rankedList.get(i);
            List<GradeEntry> curGrades = grades.stream()
                .filter(g -> 
                    g.getStudentNumber().equals(curStudent.getStudentNumber())
                )
                .toList();

            topPerformers.put(
                curStudent.getName(), 
                calculateAverage(curGrades)
                
            );
        }

        return new ClassSummary(
            students.stream().count(),
            grades.stream().count(),
            calculateAverage(grades),
            getHighestGrade(grades),
            getLowestGrade(grades), 
            topPerformers
        );
    }

}
