package com.agaoglu.book.bookorder.application.port.out.persistence.repository;

import com.agaoglu.book.bookorder.domain.model.Book;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookRepository {

    Book saveBook(Book book);

    Optional<Book> findByIsbn(String isbn);

    Optional<Book> findByIdBookEntity(UUID bookId);

    List<Book> findBooksByIds(List<UUID> bookIds);
}
