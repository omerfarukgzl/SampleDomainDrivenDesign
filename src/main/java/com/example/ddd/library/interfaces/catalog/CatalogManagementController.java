package com.example.ddd.library.interfaces.catalog;

import com.example.ddd.library.application.port.CreateBookUseCase;
import com.example.ddd.library.application.port.GetBookUseCase;
import com.example.ddd.library.application.request.CreateBookCommand;
import com.example.ddd.library.application.response.BookResponse;
import org.springframework.web.bind.annotation.*;

@RestController
public class CatalogManagementController {

    private final CreateBookUseCase createBookService;
    private final GetBookUseCase getBookService;

    public CatalogManagementController(CreateBookUseCase createBookService, GetBookUseCase getBookService){
        this.createBookService = createBookService;
        this.getBookService = getBookService;
    }




    @PostMapping
    public BookResponse create(@RequestBody CreateBookCommand command) {
        return createBookService.createBook(command);
    }


    @GetMapping("/{id}")
    public BookResponse get(@PathVariable String id) {
        return getBookService.getById(id);
    }




}
