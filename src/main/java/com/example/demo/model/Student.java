package com.example.demo.model;

public class Student {
    private Long id;
    private String fullName;
    private String course;

    public Student(Long id, String fullName, String course) {
        this.id = id;
        this.fullName = fullName;
        this.course = course;
    }

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getCourse() { return course; }
}