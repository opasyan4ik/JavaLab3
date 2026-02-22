package com.example.demo.controller;

import com.example.demo.model.Todo;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/todos")
public class TodoController {

    private List<Todo> todos = new ArrayList<>();

    public TodoController() {
        todos.add(new Todo(1L, "Купить молоко", true));
        todos.add(new Todo(2L, "Сделать домашку", false));
        todos.add(new Todo(3L, "Погулять с собакой", true));
    }


    // /todos?completed=true
    @GetMapping
    public List<Todo> getTodos(@RequestParam(required = false) Boolean completed) {
        if (completed == null) {
            return todos;
        }
        List<Todo> filteredTodos = new ArrayList<>();
        for (Todo todo : todos) {
            if (todo.isCompleted() == completed) {
                filteredTodos.add(todo);
            }
        }

        return filteredTodos;
    }
}