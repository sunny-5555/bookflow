package com.example.bookflow.core.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "book")
public class Book {
    @Id
    int id;

    String title;
    String author;
    String genre;
    int pages;

    @Column(name = "short_description", columnDefinition = "TEXT")
    String shortDescription;
    String languages;
}
