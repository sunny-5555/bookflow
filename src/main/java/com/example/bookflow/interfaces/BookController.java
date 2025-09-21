package com.example.bookflow.interfaces;

import com.example.bookflow.core.model.Book;
import com.example.bookflow.core.service.BookService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BookController {
    private final BookService bookService;

    BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hallo Spring Boot!";
    }

    @GetMapping("/books")
    public List<Book> getBooks() {
        return bookService.findAllBooks();
    }
}
