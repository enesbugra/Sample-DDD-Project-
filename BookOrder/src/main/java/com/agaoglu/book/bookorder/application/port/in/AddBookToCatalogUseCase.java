package com.agaoglu.book.bookorder.application.port.in;

import com.agaoglu.book.bookorder.domain.model.Book;

public interface AddBookToCatalogUseCase {

    void execute(Book book);
}
