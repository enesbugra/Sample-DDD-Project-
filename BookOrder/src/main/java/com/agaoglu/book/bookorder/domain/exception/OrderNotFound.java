package com.agaoglu.book.bookorder.domain.exception;

public class OrderNotFound extends RuntimeException{
    public OrderNotFound(String message) {
        super(message);
    }
}
