package com.example.ddd.library.domain.model.valueObject;

public record Title(String value) {

    public Title {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
    }
}