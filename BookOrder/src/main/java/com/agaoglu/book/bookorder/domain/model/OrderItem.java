package com.agaoglu.book.bookorder.domain.model;

import java.util.UUID;

public class OrderItem {

    private UUID bookId;

    private Integer quantity;

    private double price;

    public OrderItem(UUID bookId, Integer quantity) {
        this.bookId = bookId;
        this.quantity = quantity;
    }

    public UUID getBookId() {
        return bookId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setBookId(UUID bookId) {
        this.bookId = bookId;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
