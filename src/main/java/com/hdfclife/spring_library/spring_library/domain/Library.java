package com.hdfclife.spring_library.spring_library.domain;

import java.util.List;

public class Library {
    private String name;
    private List<Book> books;
    private Member member;

    // Default constructor
    public Library() {}

    // Setters for Setter Injection of properties
    public void setName(String name) {
        this.name = name;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }



    public void setMember(Member member) {
        this.member = member;
    }

    // Method to display the library details
    public void displayLibraryInfo() {
        System.out.println("Library: " + name);
        System.out.println("Member: " + member);
        System.out.println("Books:");
        for (Book book : books) {
            System.out.println("  " + book);
        }
    }
}