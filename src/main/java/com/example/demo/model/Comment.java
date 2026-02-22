package com.example.demo.model;

public class Comment {
    private Long id;
    private String text;
    private String author;

    public Comment(Long id, String text, String author) {
        this.id = id;
        this.text = text;
        this.author = author;
    }

    // Геттеры
    public Long getId() { return id; }
    public String getText() { return text; }
    public String getAuthor() { return author; }

    // Сеттер ТОЛЬКО для текста (так как автора менять нельзя)
    public void setText(String text) { this.text = text; }
}