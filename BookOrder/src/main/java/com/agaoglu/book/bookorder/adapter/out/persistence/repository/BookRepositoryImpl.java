package com.agaoglu.book.bookorder.adapter.out.persistence.repository;

import com.agaoglu.book.bookorder.adapter.out.persistence.entity.BookEntity;
import com.agaoglu.book.bookorder.adapter.out.persistence.mapper.BookPersistenceMapper;
import com.agaoglu.book.bookorder.application.port.out.persistence.repository.BookRepository;
import com.agaoglu.book.bookorder.domain.model.Book;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

@Repository
public class BookRepositoryImpl implements BookRepository {

    private final JpaBookRepository jpaBookRepository;

    private final BookPersistenceMapper bookPersistenceMapper;

    public BookRepositoryImpl(JpaBookRepository jpaBookRepository, BookPersistenceMapper bookPersistenceMapper) {
        this.jpaBookRepository = jpaBookRepository;
        this.bookPersistenceMapper = bookPersistenceMapper;
    }

    @Override
    public Book saveBook(Book book) {
        BookEntity bookEntity = bookPersistenceMapper.toEntity(book);
        bookEntity = jpaBookRepository.save(bookEntity);
        return bookPersistenceMapper.toDomain(bookEntity);
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        Optional<BookEntity> bookEntity = jpaBookRepository.findByIsbn(isbn);
        AtomicReference<Optional<Book>> bookOpt = new AtomicReference<>();
        bookEntity.ifPresentOrElse(bookInDb -> bookOpt.set(Optional.ofNullable(bookPersistenceMapper.toDomain(bookInDb))), () -> bookOpt.set(Optional.empty()) );
        return bookOpt.get();
    }

    @Override
    public Optional<Book> findByIdBookEntity(UUID bookId) {
        Optional<BookEntity> bookEntity = jpaBookRepository.findById(bookId);
        AtomicReference<Optional<Book>> bookOpt = new AtomicReference<>();
        bookEntity.ifPresentOrElse(bookInDb -> bookOpt.set(Optional.ofNullable(bookPersistenceMapper.toDomain(bookInDb))), () -> bookOpt.set(Optional.empty()) );
        return bookOpt.get();
    }

    @Override
    public List<Book> findBooksByIds(List<UUID> bookIds) {
        return jpaBookRepository.findAllById(bookIds).stream().map(bookPersistenceMapper::toDomain).toList();
    }
}
