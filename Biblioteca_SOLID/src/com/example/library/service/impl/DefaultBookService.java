
package com.example.library.service.impl;

import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import com.example.library.service.BookService;

import java.util.List;
import java.util.Optional;

/** Servicio de libros (single responsibility). */
public class DefaultBookService implements BookService {
    private final BookRepository repo;

    public DefaultBookService(BookRepository repo) {
        this.repo = repo;
    }

    @Override
    public Book addBook(Book book) {
        return repo.save(book);
    }

    @Override
    public Optional<Book> findById(String id) {
        return repo.findById(id);
    }

    @Override
    public List<Book> listAll() {
        return repo.findAll();
    }
}

