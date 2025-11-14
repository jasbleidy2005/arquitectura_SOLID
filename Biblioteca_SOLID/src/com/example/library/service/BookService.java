
package com.example.library.service;

import com.example.library.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookService {
    Book addBook(Book book);
    Optional<Book> findById(String id);
    List<Book> listAll();
}

