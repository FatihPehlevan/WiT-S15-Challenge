package com.workintech.librarysystem.person;

import com.workintech.librarysystem.book.Book;
import com.workintech.librarysystem.enums.BookStatus;
import java.util.HashSet;
import java.util.Set;

public class Reader extends Person{

    private Set<Book> books = new HashSet<>();

    public Reader(long id, String name) {
        super(id, name);
    }

    public void showBooks(){
        System.out.println(books);
    }

    public void borrowBook(Book book){
        if(book == null) {
            System.out.println("Invalid choice.");
            return;
        }
        if(book.getStatus() == BookStatus.BORROWED) {
            System.out.println("This book is already borrowed.");
            return;
        }

        boolean isAdded = books.add(book);

        if (isAdded) {
            book.updateStatus(BookStatus.BORROWED);
            book.changeOwner(this);
            System.out.println(book.getTitle() + " borrowed.");
        }
        else System.out.println("The reader already has " + book.getTitle());
    }

    public void returnBook(Book book){
        if(book == null) {
            System.out.println("Invalid choice.");
            return;
        }
        boolean isRemoved = books.remove(book);

        if (isRemoved) {
            book.updateStatus(BookStatus.AVAILABLE);
            book.changeOwner(null);
            System.out.println(book.getTitle() + " returned.");
        }
        else System.out.println("The reader didn't borrow " + book.getTitle());
    }


    @Override
    public String whoYouAre() {
        return "I'm a reader.";
    }
}
