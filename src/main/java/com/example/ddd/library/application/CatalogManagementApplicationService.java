package com.example.ddd.library.application;

import com.example.ddd.library.application.port.CreateBookUseCase;
import com.example.ddd.library.application.port.GetBookUseCase;
import com.example.ddd.library.application.request.CreateBookCommand;
import com.example.ddd.library.application.response.BookResponse;
import com.example.ddd.library.domain.model.aggregate.Book;
import com.example.ddd.library.domain.model.valueObject.BookId;
import com.example.ddd.library.domain.model.valueObject.ISBN;
import com.example.ddd.library.domain.model.valueObject.Title;
import com.example.ddd.library.domain.port.CatalogManagementRepository;
import com.example.ddd.library.domain.service.CatalogManagementService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CatalogManagementApplicationService
        implements CreateBookUseCase, GetBookUseCase {

    private final CatalogManagementRepository repository;
    private final CatalogManagementService catalogManagementDomainService;


    public CatalogManagementApplicationService(CatalogManagementRepository repository) {
        this.repository = repository;
        this.catalogManagementDomainService = new CatalogManagementService();
    }

    public BookResponse createBook(CreateBookCommand cmd) {

        if (repository.findByIsbn(cmd.isbn()).isPresent()) {
            throw new IllegalStateException("ISBN already exists: " + cmd.isbn());
        }

        Book book = new Book(
                new BookId(UUID.randomUUID()),
                new Title(cmd.title()),
                new ISBN(cmd.isbn()),
                List.of(),
                List.of()
        );

        catalogManagementDomainService.validateCategories(book);
        repository.save(book);
        return new BookResponse(book.getId().value().toString(), book.getTitle().value());
    }

    public BookResponse getById(String id) {
        return repository.findById(new BookId(UUID.fromString(id)))
                .map(b -> new BookResponse(b.getId().value().toString(), b.getTitle().value()))
                .orElseThrow();
    }

}
