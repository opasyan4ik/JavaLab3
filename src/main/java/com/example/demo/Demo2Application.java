package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController // Добавляем сюда, чтобы класс мог обрабатывать запросы
public class Demo2Application {

    public static void main(String[] args) {
        SpringApplication.run(Demo2Application.class, args);
    }

    // 1. Этот метод для проверки в БРАУЗЕРЕ (GET запрос)
    // Просто перейди на http://localhost:8080/hello
    @GetMapping("/hello")
    public String sayHello() {
        return "Сервер работает! Теперь попробуй отправить POST запрос.";
    }

    // 2. Тот самый POST запрос
    @PostMapping("/test")
    public String handlePost(@RequestBody String body) {
        System.out.println("Лог в консоли IDE: " + body);
        return "POST запрос успешно принят! Тело: " + body;
    }
}