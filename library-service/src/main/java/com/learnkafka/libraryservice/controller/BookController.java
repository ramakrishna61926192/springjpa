package com.learnkafka.libraryservice.controller;


import com.learnkafka.libraryservice.model.Book;
import com.learnkafka.libraryservice.service.BookRequest;
import com.learnkafka.libraryservice.service.BookService;
import com.learnkafka.libraryservice.service.BookSummary;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<BookSummary> create(@RequestBody @Valid BookRequest request) {
        Book saved = bookService.createBook(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(BookSummary.from(saved));
    }

    @GetMapping
    public List<BookSummary> list() {
        return bookService.listBooks().stream().map(BookSummary::from).toList();
    }

    @GetMapping(params = "authorId")
    public List<BookSummary> listByAuthor(@RequestParam Long authorId) {
        return bookService.listBooksByAuthor(authorId)
                .stream()
                .map(BookSummary::from)
                .toList();
    }
}
