package com.learnkafka.libraryservice.service;

import com.learnkafka.libraryservice.model.Author;
import com.learnkafka.libraryservice.model.Book;
import com.learnkafka.libraryservice.repository.AuthorRepository;
import com.learnkafka.libraryservice.repository.BookRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional
    public Book createBook(BookRequest request) {
        Author author = authorRepository.findById(request.authorId())
                .orElseThrow(() -> new EntityNotFoundException("Author not found: " + request.authorId()));

        Book book = new Book();
        book.setTitle(request.title());
        book.setIsbn(request.isbn());
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    public List<Book> listBooks() {
        return bookRepository.findAll();
    }

    public List<Book> listBooksByAuthor(Long authorId) {
        return bookRepository.findByAuthorId(authorId);
    }
}
