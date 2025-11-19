package com.agaoglu.book.bookorder.adapter.in.web.advice;

import com.agaoglu.book.bookorder.domain.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BookNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleBookNotFound(BookNotFoundException ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(BookOutOfStockException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleBookOutOfStock(BookOutOfStockException ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(OrderNotFound.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String orderNotFound(OrderNotFound ex) {
        return ex.getMessage();
    }
}
