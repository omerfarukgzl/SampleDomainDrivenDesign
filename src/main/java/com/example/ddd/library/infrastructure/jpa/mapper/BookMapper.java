package com.example.ddd.library.infrastructure.jpa.mapper;

import com.example.ddd.library.domain.model.aggregate.Book;
import com.example.ddd.library.domain.model.valueObject.BookId;
import com.example.ddd.library.domain.model.valueObject.ISBN;
import com.example.ddd.library.domain.model.valueObject.Title;
import com.example.ddd.library.infrastructure.jpa.entity.BookEntity;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {


    public BookEntity toEntity(Book book) {
        return new BookEntity(book.getId().value(), book.getTitle().value(),
                book.getIsbn().value()
        );
    }


    public Book toDomain(BookEntity entity) {
        return new Book(new BookId(entity.getId()),
                new Title(entity.getTitle()),
                new ISBN(entity.getIsbn()),
                java.util.List.of(),
                java.util.List.of()
        );
    }
}