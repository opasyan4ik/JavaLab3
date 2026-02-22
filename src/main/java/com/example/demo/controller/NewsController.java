package com.example.demo.controller;

import com.example.demo.model.News;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/news")
public class NewsController {

    private List<News> newsList = new ArrayList<>();

    public NewsController() {
        newsList.add(new News(1L, "Java 21 Released", "New features...", true));
        newsList.add(new News(2L, "Secret Draft", "Do not publish...", false));
        newsList.add(new News(3L, "Spring Boot 3", "Updated...", true));
    }

    // Пример запроса: /news?published=true или /news?published=false
    @GetMapping
    public List<News> getNews(@RequestParam(required = false) Boolean published) {
        if (published == null) {
            return newsList;
        }
        List<News> filteredNews = new ArrayList<>();
        for (News n : newsList) {
            if (n.isPublished() == published) {
                filteredNews.add(n);
            }
        }

        return filteredNews;
    }
}