package com.workintech.librarysystem.book;

import com.workintech.librarysystem.enums.BookCategory;

import java.time.LocalDate;

public class StudyBook extends Book{

    public StudyBook(long bookID, String author, String name, double price, int edition, LocalDate dateOfPurchase) {
        super(bookID, author, name, price, edition, dateOfPurchase);
    }

    @Override
    public BookCategory getBookCategory() {
        return BookCategory.STUDYBOOK;
    }
}
