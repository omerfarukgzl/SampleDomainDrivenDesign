package com.example.ddd.library.domain.model.valueObject;

public record ISBN(String value) {

    public ISBN {
        if (value == null || !value.matches("\\d{13}")) {
            throw new IllegalArgumentException("ISBN must be 13 digits");
        }
    }
}