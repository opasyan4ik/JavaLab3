package com.example.demo.controller;

import com.example.demo.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
@RestController
@RequestMapping("/books")
public class BookController {

    private List<Book> books = new ArrayList<>();

    public BookController() {
        books.add(new Book(1L, "Harry Potter", "Rowling", 1997));
        books.add(new Book(2L, "It", "King", 1986));
        books.add(new Book(3L, "The Green Mile", "King", 1996));
    }

    // Пример запроса: /books?author=King
    @GetMapping
    public List<Book> getBooks(@RequestParam(required = false) String author) {

        // 1. Если автор не указан (null), сразу возвращаем все книги
        if (author == null) {
            return books;
        }

        // 2. Создаем пустой список для книг конкретного автора
        List<Book> foundBooks = new ArrayList<>();

        // 3. Проходим циклом по всем нашим книгам
        for (Book b : books) {
            // 4. Сравниваем автора книги с тем, что ввел пользователь
            // .equalsIgnoreCase позволяет найти "King", если ввели "king"
            if (b.getAuthor().equalsIgnoreCase(author)) {
                foundBooks.add(b);
            }
        }

        // 5. Возвращаем только список найденных книг
        return foundBooks;
    }
}