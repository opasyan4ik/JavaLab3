package com.example.demo.model;

public class Order {
    private Long id;
    private String productName;
    private Integer quantity;
    private String status; // "NEW", "SENT", "DELIVERED"

    public Order(Long id, String productName, Integer quantity, String status) {
        this.id = id;
        this.productName = productName;
        this.quantity = quantity;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getProductName() { return productName; }
    public Integer getQuantity() { return quantity; }
    public String getStatus() { return status; }

    // Сеттер нужен только для статуса, так как по заданию обновляем только его
    public void setStatus(String status) { this.status = status; }
}