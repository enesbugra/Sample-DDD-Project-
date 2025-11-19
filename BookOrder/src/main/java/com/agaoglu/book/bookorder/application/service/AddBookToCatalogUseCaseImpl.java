package com.agaoglu.book.bookorder.application.service;

import com.agaoglu.book.bookorder.application.port.in.AddBookToCatalogUseCase;
import com.agaoglu.book.bookorder.application.port.out.persistence.repository.BookRepository;
import com.agaoglu.book.bookorder.domain.model.Book;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class AddBookToCatalogUseCaseImpl implements AddBookToCatalogUseCase {
    private final BookRepository bookRepository;

    public AddBookToCatalogUseCaseImpl( BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void execute(Book book) {
        Optional<Book> bookInDb = bookRepository.findByIsbn(book.getIsbn());
        AtomicReference<Book> bookToBeSaved = new AtomicReference<>();
        bookInDb.ifPresentOrElse(domainObject -> bookToBeSaved.set(domainObject.incrementStock(bookInDb.get().getStockQuantity())), () -> bookToBeSaved.set(book));
        bookRepository.saveBook(bookToBeSaved.get());
    }
}
