package com.workintech.librarysystem.library;

import com.workintech.librarysystem.book.Book;
import com.workintech.librarysystem.person.Reader;

public class Loan {
    private final Book book;
    private final Reader reader;
    private final Bill bill;

    public Loan(Book book, Reader reader) {
        this.book = book;
        this.reader = reader;
        this.bill = new Bill(book.getPrice());
    }

    public Book getBook() {
        return book;
    }

    public Reader getReader() {
        return reader;
    }

    public Bill getBill() {
        return bill;
    }
}
