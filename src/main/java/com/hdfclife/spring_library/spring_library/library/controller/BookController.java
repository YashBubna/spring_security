package com.example.library.controller;

import com.example.library.model.Book;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/books")
public class BookController {

    private final List<Book> bookList = new ArrayList<>();
    private long nextId = 1;

    public BookController() {
        // Initialize with some mock data
        bookList.add(new Book(nextId++, "The Lord of the Rings", "J.R.R. Tolkien", "9780618053267", true));
        bookList.add(new Book(nextId++, "1984", "George Orwell", "9780451524935", true));
        bookList.add(new Book(nextId++, "To Kill a Mockingbird", "Harper Lee", "9780061120084", false));
    }

    // Public endpoint (no auth required)
    @GetMapping("/public")
    public String getPublicBooks(Model model) {
        model.addAttribute("books", bookList);
        return "books_public"; // Returns books_public.html
    }

    // Student/Librarian/Admin access
    @GetMapping
    @PreAuthorize("hasAnyRole('STUDENT', 'LIBRARIAN', 'ADMIN')")
    public String getBooks(Model model) {
        model.addAttribute("books", bookList);
        return "books_full"; // Returns books_full.html with detailed info
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('STUDENT', 'LIBRARIAN', 'ADMIN')")
    public String getBookById(@PathVariable Long id, Model model) {
        Optional<Book> book = bookList.stream().filter(b -> b.getId().equals(id)).findFirst();
        book.ifPresent(b -> model.addAttribute("book", b));
        return "book_details"; // Returns book_details.html
    }

    @PostMapping("/{id}/reserve")
    @PreAuthorize("hasRole('STUDENT')")
    public String reserveBook(@PathVariable Long id) {
        Optional<Book> book = bookList.stream().filter(b -> b.getId().equals(id)).findFirst();
        book.ifPresent(b -> {
            if (b.isAvailable()) {
                b.setAvailable(false);
                // In a real app, you would add a reservation record here
            }
        });
        return "redirect:/books";
    }

    // Librarian/Admin access
    @PostMapping("/add")
    @PreAuthorize("hasRole('LIBRARIAN')")
    public String addBook(@ModelAttribute Book book) {
        book.setId(nextId++);
        bookList.add(book);
        return "redirect:/books";
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('LIBRARIAN')")
    public String updateBook(@PathVariable Long id, @ModelAttribute Book updatedBook) {
        Optional<Book> book = bookList.stream().filter(b -> b.getId().equals(id)).findFirst();
        book.ifPresent(b -> {
            b.setTitle(updatedBook.getTitle());
            b.setAuthor(updatedBook.getAuthor());
            b.setIsbn(updatedBook.getIsbn());
            b.setAvailable(updatedBook.isAvailable());
        });
        return "redirect:/books";
    }

    // Admin access
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteBook(@PathVariable Long id) {
        bookList.removeIf(book -> book.getId().equals(id));
        return "redirect:/books";
    }
}