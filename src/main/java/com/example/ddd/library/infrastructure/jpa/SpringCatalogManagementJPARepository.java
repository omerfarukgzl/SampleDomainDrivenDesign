package com.example.ddd.library.infrastructure.jpa;

import com.example.ddd.library.infrastructure.jpa.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.print.Book;
import java.util.Optional;
import java.util.UUID;


public interface SpringCatalogManagementJPARepository extends JpaRepository<BookEntity, UUID> {

    Optional<BookEntity> findByIsbn(String isbn);
}
