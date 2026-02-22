package com.example.demo.model;

public class News {
    private Long id;
    private String title;
    private String content;
    private boolean published;

    public News(Long id, String title, String content, boolean published) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.published = published;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public boolean isPublished() { return published; }
}