package com.doj0.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.doj0.model.Subject;

public class SubjectService {
    private Map<String, Subject> subjects;

    public SubjectService() {
        subjects = new HashMap<>();
    }

    public Subject findSubject() {
        return null;
    }

    public void createSubject() {}

    // Getters 

    public List<Subject> getSubjects() {
        return List.copyOf(subjects.values());
    }

    // Helpers

    private String generateSubjectCode() {
        return "";
    }
}
