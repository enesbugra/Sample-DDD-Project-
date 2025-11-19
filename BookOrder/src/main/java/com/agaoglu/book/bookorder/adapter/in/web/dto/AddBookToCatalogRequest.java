package com.agaoglu.book.bookorder.adapter.in.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record AddBookToCatalogRequest(@NotBlank(message = "ISBN must not be blank") String isbn,
                                      @NotBlank(message = "author must not be blank") String author,
                                      @NotBlank(message = "title must not be blank") String title,
                                      @Min(1) double price,
                                      @Min(1) int stockQuantity) {
}
