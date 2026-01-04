package com.example.ddd.library.infrastructure.jpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "books")
public class BookEntity {

    @Id
    private UUID id;

    private String title;
    private String isbn;

    protected BookEntity() {}

    public BookEntity(UUID id, String title, String isbn) {
        this.id = id;
        this.title = title;
        this.isbn = isbn;
    }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public String getIsbn() { return isbn; }
}

