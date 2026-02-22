package com.example.demo.controller;

import com.example.demo.model.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private List<Order> orders = new ArrayList<>();

    public OrderController() {
        orders.add(new Order(1L, "Laptop", 1, "NEW"));
        orders.add(new Order(2L, "Mouse", 2, "SENT"));
        orders.add(new Order(3L, "Keyboard", 1, "NEW"));
    }

    // 1. ПОЛУЧИТЬ ЗАКАЗЫ (с фильтрацией по статусу)
    @GetMapping
    public List<Order> getOrders(@RequestParam(required = false) String status) {
        // Если статус не указан, отдаем всё
        if (status == null) {
            return orders;
        }

        List<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (o.getStatus().equalsIgnoreCase(status)) {
                result.add(o);
            }
        }
        return result;
    }

    // 2. ОБНОВИТЬ ТОЛЬКО СТАТУС (PATCH)
    // URL будет выглядеть так: /orders/1/status?newStatus=DELIVERED
    @PatchMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(
            @PathVariable Long id,        // Берем id из самого адреса (/orders/1/...)
            @RequestParam String newStatus // Берем новый статус из параметров (?newStatus=...)
    ) {
        // Просто ищем заказ в цикле по его ID
        for (Order order : orders) {
            if (order.getId().equals(id)) {
                // Нашли! Меняем только статус
                order.setStatus(newStatus);
                // Сразу возвращаем обновленный объект и выходим из метода
                return ResponseEntity.ok(order);
            }
        }

        // Если цикл закончился, а мы ничего не вернули — значит, ID не найден
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}