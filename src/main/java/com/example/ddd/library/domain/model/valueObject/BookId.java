package com.example.ddd.library.domain.model.valueObject;

import java.util.UUID;

public record BookId (UUID value){
    public BookId {
        if (value == null) {
            throw new IllegalArgumentException("BookId cannot be null");
        }
    }
}
