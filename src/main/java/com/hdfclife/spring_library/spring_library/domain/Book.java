package com.hdfclife.spring_library.spring_library.domain;

public class Book {
    private final int id;
    private final String title;
    private final String author;

    // Constructor for Constructor Injection
    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return "Book [id=" + id + ", title='" + title + '\'' + ", author='" + author + '\'' + ']';
    }
}