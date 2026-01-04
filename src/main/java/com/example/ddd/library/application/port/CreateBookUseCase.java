package com.example.ddd.library.application.port;

import com.example.ddd.library.application.request.CreateBookCommand;
import com.example.ddd.library.application.response.BookResponse;

public interface CreateBookUseCase {
    BookResponse createBook(CreateBookCommand cmd) ;
}
