package com.example.ddd.library.infrastructure.jpa;

import com.example.ddd.library.domain.model.aggregate.Book;
import com.example.ddd.library.domain.model.valueObject.BookId;
import com.example.ddd.library.domain.port.CatalogManagementRepository;
import com.example.ddd.library.infrastructure.jpa.mapper.BookMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class CatalogManagementJPARepository implements CatalogManagementRepository {

    private final SpringCatalogManagementJPARepository jpa;
    private final BookMapper mapper;


    public CatalogManagementJPARepository(SpringCatalogManagementJPARepository jpa, BookMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public void save(Book book) {
        jpa.save(mapper.toEntity(book));
    }

    @Override
    public Optional<Book> findById(BookId id) {
        return jpa.findById(id.value()).map(mapper::toDomain);
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return jpa.findByIsbn(isbn).map(mapper::toDomain);
    }

}
