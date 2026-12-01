package com.doj0.model;

public class Subject {
    private String code; 
    private String name; 
    private String description;

    public Subject(String code, String name) {
        this.code = code;
        this.name =name; 
    }

    public Subject(String code, String name, String description) {
        this.code = code;
        this.name = name; 
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
