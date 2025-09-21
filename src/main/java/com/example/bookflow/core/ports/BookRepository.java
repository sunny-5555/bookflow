package com.example.bookflow.core.ports;

import com.example.bookflow.core.model.Book;

import java.util.List;

public interface BookRepository {
    List<Book> findAll();
}
