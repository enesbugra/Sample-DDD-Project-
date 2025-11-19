package com.agaoglu.book.bookorder.adapter.in.web.mapper;


import com.agaoglu.book.bookorder.adapter.in.web.dto.AddBookToCatalogRequest;
import com.agaoglu.book.bookorder.domain.model.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {

    Book toDomain(AddBookToCatalogRequest request);

}
