package com.example.demo.controller;

import com.example.demo.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    public ProductController() {
        // Добавим товары разных цен
        products.add(new Product(1L, "iPhone 13", 1000.0));
        products.add(new Product(2L, "Samsung S21", 800.0));
        products.add(new Product(3L, "Xiaomi Redmi", 300.0));
        products.add(new Product(4L, "Nokia 3310", 50.0));
    }

    // Пример: /products?minPrice=500  ИЛИ /products?name=iPhone
    @GetMapping
    public List<Product> getProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice
    ) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {

            if (name != null && !p.getName().toLowerCase().contains(name.toLowerCase())) {
                continue;
            }
            if (minPrice != null && p.getPrice() < minPrice) {
                continue;
            }
            if (maxPrice != null && p.getPrice() > maxPrice) {
                continue;
            }
            result.add(p);
        }

        return result;
    }
}