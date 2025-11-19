package com.agaoglu.book.bookorder.adapter.in.web.controller;

import com.agaoglu.book.bookorder.adapter.in.web.dto.AddBookToCatalogRequest;
import com.agaoglu.book.bookorder.adapter.in.web.mapper.BookMapper;
import com.agaoglu.book.bookorder.application.port.in.AddBookToCatalogUseCase;
import com.agaoglu.book.bookorder.application.port.in.ChangeBookPrice;
import com.agaoglu.book.bookorder.domain.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/book")
public class BookController {

    private final AddBookToCatalogUseCase addBookToCatalogUseCase;

    private final ChangeBookPrice changeBookPrice;

    private final BookMapper bookMapper;

    public BookController(AddBookToCatalogUseCase addBookToCatalogUseCase, ChangeBookPrice changeBookPrice, BookMapper bookMapper) {
        this.addBookToCatalogUseCase = addBookToCatalogUseCase;
        this.changeBookPrice = changeBookPrice;
        this.bookMapper = bookMapper;
    }

    @PostMapping
    public void addBook(@RequestBody AddBookToCatalogRequest addBookToCatalogRequest) {
        Book book = bookMapper.toDomain(addBookToCatalogRequest);
        addBookToCatalogUseCase.execute(book);
    }

    @PatchMapping("/{bookId}/price")
    public void changeBookPrice(@PathVariable UUID bookId, @RequestParam double newPrice) {
        changeBookPrice.execute(bookId, newPrice);
    }
}
