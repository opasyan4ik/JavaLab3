package com.example.demo.controller;

import com.example.demo.model.Comment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/comments")
public class CommentController {

    private List<Comment> comments = new ArrayList<>();

    public CommentController() {
        comments.add(new Comment(1L, "Круто!", "User1"));
        comments.add(new Comment(2L, "Не согласен.", "User2"));
    }

    // 1. ПОЛУЧИТЬ ВСЕ КОММЕНТАРИИ
    @GetMapping
    public List<Comment> getAllComments() {
        return comments;
    }

    // 2. ИЗМЕНИТЬ ТЕКСТ КОММЕНТАРИЯ (PATCH)
    // URL: /comments/1
    @PatchMapping("/{id}")
    public ResponseEntity<Comment> updateCommentText(
            @PathVariable Long id,    // Берем ID из адреса
            @RequestBody String newText // Берем новый текст из тела запроса
    ) {
        // Просто ищем комментарий в цикле
        for (Comment c : comments) {
            if (c.getId().equals(id)) {
                // Нашли — меняем текст
                c.setText(newText);
                return ResponseEntity.ok(c);
            }
        }

        // Не нашли — отдаем 404
        return ResponseEntity.notFound().build();
    }
}