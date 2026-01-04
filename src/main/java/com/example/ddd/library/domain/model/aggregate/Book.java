package com.example.ddd.library.domain.model.aggregate;

import com.example.ddd.library.domain.model.valueObject.BookId;
import com.example.ddd.library.domain.model.valueObject.Category;
import com.example.ddd.library.domain.model.valueObject.ISBN;
import com.example.ddd.library.domain.model.valueObject.Title;

import java.util.List;
import java.util.Objects;

// Root Aggregate
public class Book {

    private final BookId id;
    private Title title;
    private ISBN isbn;
    private List<Author> authors;
    private List<Category> categories;

    public Book(BookId id, Title title, ISBN isbn,
                List<Author> authors, List<Category> categories) {

        Objects.requireNonNull(title);
        Objects.requireNonNull(isbn);
        Objects.requireNonNull(authors);

        this.id = id;
        this.title = title;
        this.isbn = isbn;
        this.authors = authors;
        this.categories = categories;
    }

    public BookId getId() { return id; }
    public Title getTitle() { return title; }
    public ISBN getIsbn() { return isbn; }
    public List<Author> getAuthors() { return authors; }
    public List<Category> getCategories() { return categories; }

    // Entity kendi iç kurallarını korur
    public void changeTitle(Title newTitle) {
        if (newTitle == null) {
            throw new IllegalArgumentException("Title cannot be null");
        }
        this.title = newTitle;
    }



}
