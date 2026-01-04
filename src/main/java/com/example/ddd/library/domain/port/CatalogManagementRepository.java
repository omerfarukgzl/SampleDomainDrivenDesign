package com.example.ddd.library.domain.port;

import com.example.ddd.library.domain.model.aggregate.Book;
import com.example.ddd.library.domain.model.valueObject.BookId;

import java.util.Optional;

public interface CatalogManagementRepository {

    void save(Book book);

    Optional<Book> findById(BookId id);

    Optional<Book> findByIsbn(String isbn);

}
