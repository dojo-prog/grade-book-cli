package com.doj0.dto;

import java.util.Map;

public class ClassSummary {
    private long totalStudents; 
    private long totalGradeEntries; 
    private double classAverage; 
    private double highestGrade;
    private double lowestGrade; 
    private Map<String, Double> topPerformers;

    public ClassSummary(
        long totalStudents, 
        long totalGradeEntries, 
        double classAverage, 
        double highestGrade,
        double lowestGrade, 
        Map<String, Double> topPerformers
    ) {
        this.totalStudents = totalStudents;
        this.totalGradeEntries = totalGradeEntries;
        this.classAverage = classAverage;
        this.highestGrade = highestGrade;
        this.lowestGrade = lowestGrade;
        this.topPerformers = topPerformers;
    }

    // Getters

    public long getTotalStudents() {
        return totalStudents;
    }

    public long getTotalGradeEntries() {
        return totalGradeEntries;
    }

    public double getClassAverage() {
        return classAverage;
    }

    public double getHighestGrade() {
        return highestGrade;
    }

    public double getLowestGrade() {
        return lowestGrade;
    }

    public Map<String, Double> getTopPerformers() {
        return topPerformers;
    }
}
