package com.example.demo.model;

public class Book {
    private Long id;
    private String title;
    private String author;
    private Integer year;

    // Конструктор
    public Book(Long id, String title, String author, Integer year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    // Геттеры
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public Integer getYear() { return year; }
}