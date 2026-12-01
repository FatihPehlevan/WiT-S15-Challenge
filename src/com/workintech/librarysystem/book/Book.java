package com.workintech.librarysystem.book;

import com.workintech.librarysystem.enums.BookCategory;
import com.workintech.librarysystem.enums.BookStatus;
import com.workintech.librarysystem.person.Reader;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Book {

    private final long bookID;
    private final String author;
    private final String name;
    private final double price;
    private BookStatus status;
    private final int edition;
    private final LocalDate dateOfPurchase;
    private Reader owner;
    private final BookCategory bookCategory;

    public Book(long bookID, String author, String name, double price, int edition, LocalDate dateOfPurchase,
                BookCategory bookCategory) {
        this.bookID = bookID;
        this.author = author;
        this.name = name;
        this.price = price;
        this.edition = edition;
        this.dateOfPurchase = dateOfPurchase;
        this.status = BookStatus.AVAILABLE;
        this.owner = null;
        this.bookCategory = bookCategory;
    }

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

    public String getAuthor() {
        return author;
    }

    public void updateStatus(BookStatus status){
        this.status = status;
    }

    public void changeOwner(Reader reader){
        this.owner = reader;
    }

    public BookStatus getStatus() {
        return status;
    }

    public Reader getOwner() {
        return owner;
    }

    public BookCategory getBookCategory() {
        return bookCategory;
    }

    public void display(){
        System.out.println(
                "bookID=" + bookID +
                ", author='" + author + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", status=" + status +
                ", edition=" + edition +
                ", dateOfPurchase=" + dateOfPurchase +
                ", owner=" + (owner != null ? owner.getName() : "none")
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
