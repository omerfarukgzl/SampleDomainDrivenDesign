package com.example.ddd.library.application.port;

import com.example.ddd.library.application.response.BookResponse;

public interface GetBookUseCase{
 BookResponse getById(String id);
}
