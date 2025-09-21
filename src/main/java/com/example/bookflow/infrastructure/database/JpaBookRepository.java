package com.example.bookflow.infrastructure.database;

import com.example.bookflow.core.model.Book;
import com.example.bookflow.core.ports.BookRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaBookRepository extends BookRepository, JpaRepository<Book, Long> {
}
