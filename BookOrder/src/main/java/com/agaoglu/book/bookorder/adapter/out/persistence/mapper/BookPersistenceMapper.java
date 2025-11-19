package com.agaoglu.book.bookorder.adapter.out.persistence.mapper;

import com.agaoglu.book.bookorder.adapter.out.persistence.entity.BookEntity;
import com.agaoglu.book.bookorder.domain.model.Book;
import com.agaoglu.book.bookorder.domain.model.BookId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface BookPersistenceMapper {

    @Mapping(target = "id", source = "id", qualifiedByName = "bookIdToUuid")
    BookEntity toEntity(Book book);

    @Mapping(target = "id", source = "id", qualifiedByName = "uuidToBookId")
    Book toDomain(BookEntity bookEntity);

    @Named("bookIdToUuid")
    default UUID bookIdToUuid(BookId id) {
        return id != null ? id.getId() : null;
    }

    @Named("uuidToBookId")
    default BookId uuidToBookId(UUID id) {
        return id != null ? new BookId(id) : null;
    }
}
