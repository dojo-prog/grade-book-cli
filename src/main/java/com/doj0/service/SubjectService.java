package com.doj0.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.doj0.exception.DuplicateSubjectException;
import com.doj0.exception.SubjectNotFoundException;
import com.doj0.model.Subject;

public class SubjectService {
    private Map<String, Subject> subjects;

    public SubjectService() {
        subjects = new HashMap<>();
    }

    public Subject findSubject(String subjectCode) {
        Subject subject = subjects.get(subjectCode);
    
        if (subject == null) {
            throw new SubjectNotFoundException(
                "Subject does not exist"
            );
        }

        return subject;
    }

    public Subject createSubject(String name, String description) {
        boolean existing = subjects.values().stream()
            .anyMatch(s -> s.getName().equals(name));

        if (existing) {
            throw new DuplicateSubjectException(
                "A subject named " + name + " already exists"
            );
        }

        String subjectCode = generateSubjectCode(name);

        Subject newSubject = new Subject(
            subjectCode, 
            name, 
            description.length() == 0 ? null : description
        );
        subjects.put(subjectCode, newSubject);

        return newSubject;
    }

    // Getters 

    public List<Subject> getSubjects() {
        return List.copyOf(subjects.values());
    }

    // Helpers

    private String generateSubjectCode(String subjectName) {
        String padded = String.format("%05d", subjects.values().stream().count());
        return "SUB-" + subjectName.substring(0, 3).toUpperCase() + "-" + padded;
    }
}
