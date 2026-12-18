package com.example.bookapi.service;

import com.example.bookapi.model.Book;
import java.util.List;

public interface BookService {

    List<Book> getAllBooks();

    Book addBook(Book book);

    void deleteBook(Long id);
}