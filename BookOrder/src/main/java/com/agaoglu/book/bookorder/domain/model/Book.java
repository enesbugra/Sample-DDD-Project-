package com.agaoglu.book.bookorder.domain.model;

import com.agaoglu.book.bookorder.domain.exception.BookOutOfStockException;

import java.io.Serializable;

public class Book implements Serializable {

    private BookId id;
    private String isbn;
    private String title;
    private String author;
    private double price;
    private int stockQuantity;

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public BookId getId() {
        return id;
    }

    public void setId(BookId id) {
        this.id = id;
    }

    public Book decrementStock(int stockQuantity) {
        if(stockQuantity > this.stockQuantity){
            throw new BookOutOfStockException("Insufficient stock available");
        }
        this.stockQuantity -= stockQuantity;
        return this;
    }

    public Book incrementStock(int stockQuantity) {
        this.stockQuantity += stockQuantity;
        return this;
    }
}
