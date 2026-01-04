package com.example.ddd.library.domain.model.aggregate;

import com.example.ddd.library.domain.model.valueObject.AuthorId;

import javax.lang.model.element.Name;

// Child Aggregate
public class Author {
    private final AuthorId id;
    private final Name name;

    public Author(AuthorId id, Name name) {
        this.id = id;
        this.name = name;
    }

    public AuthorId getId() { return id; }
    public Name getName() { return name; }
}
