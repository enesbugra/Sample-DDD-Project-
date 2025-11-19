package com.agaoglu.book.bookorder.application.service;

import com.agaoglu.book.bookorder.application.port.in.ChangeBookPrice;
import com.agaoglu.book.bookorder.application.port.out.persistence.repository.BookRepository;
import com.agaoglu.book.bookorder.domain.exception.BookNotFoundException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ChangeBookPriceImpl implements ChangeBookPrice {

    private final BookRepository bookRepository;

    public ChangeBookPriceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    @Override
    public void execute(UUID bookId, double newPrice) {
        bookRepository.findByIdBookEntity(bookId).ifPresentOrElse(book -> {
            book.setPrice(newPrice);
            bookRepository.saveBook(book);
        }, () -> {
            throw new BookNotFoundException("Book with id " + bookId + " not found.");
        });
    }
}
