package com.example.demo.model;

public class Course {
    private Long id;
    private String title;
    private Integer duration; // hours

    public Course(Long id, String title, Integer duration) {
        this.id = id;
        this.title = title;
        this.duration = duration;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public Integer getDuration() { return duration; }
}