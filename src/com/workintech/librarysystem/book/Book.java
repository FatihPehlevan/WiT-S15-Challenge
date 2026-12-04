package com.workintech.librarysystem.book;

import com.workintech.librarysystem.enums.BookCategory;
import com.workintech.librarysystem.person.Author;
import java.time.LocalDate;
import java.util.Objects;

public abstract class Book {

    private final long bookID;
    private Author author;
    private String name;
    private double price;
    private int edition;
    private final LocalDate dateOfPurchase;

    public Book(long bookID, Author author, String name, double price, int edition, LocalDate dateOfPurchase) {
        this.bookID = bookID;
        this.author = author;
        this.name = name;
        this.price = price;
        this.edition = edition;
        this.dateOfPurchase = dateOfPurchase;
    }

    public abstract BookCategory getBookCategory();

    public long getBookID() {
        return bookID;
    }

    public double getPrice() {
        return price;
    }

    public int getEdition() {
        return edition;
    }

    public LocalDate getDateOfPurchase() {
        return dateOfPurchase;
    }

    public String getTitle(){
        return name;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setEdition(int edition) {
        this.edition = edition;
    }

    public void display(){
        System.out.println(
                "bookID=" + bookID +
                ", author='" + author.getName() + '\'' +
                ", name='" + name + '\'' +
                ", category='" + getBookCategory() + '\'' +
                ", price=" + price +
                ", edition=" + edition +
                ", dateOfPurchase=" + dateOfPurchase
        );
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Book book = (Book) object;
        return bookID == book.bookID;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(bookID);
    }
}
