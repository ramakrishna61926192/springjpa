package com.learnkafka.libraryservice.service;

import com.learnkafka.libraryservice.model.Book;

public record BookSummary(Long id, String title, String isbn, Long authorId) {
    public static BookSummary from(Book book) {
        return new BookSummary(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                book.getAuthor().getId()
        );
    }
}
