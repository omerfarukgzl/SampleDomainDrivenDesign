package com.example.ddd.library.domain.service;

import com.example.ddd.library.domain.model.aggregate.Book;
import com.example.ddd.library.domain.model.valueObject.ISBN;

public class CatalogManagementService {

    /**
     * Bir kitabın birden fazla kategoriye atanmasının kurallarını kontrol eder.
     */
    public void validateCategories(Book book) {

        if (book.getCategories().isEmpty()) {
            throw new IllegalStateException("Book must have at least one category");
        }

        if (book.getCategories().size() > 5) {
            throw new IllegalStateException("A book cannot have more than 5 categories");
        }
    }
}
