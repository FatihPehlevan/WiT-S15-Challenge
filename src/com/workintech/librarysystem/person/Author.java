package com.workintech.librarysystem.person;

import com.workintech.librarysystem.book.Book;
import java.util.HashSet;
import java.util.Set;

public class Author extends Person{

    private Set<Book> books = new HashSet<>();

    public Author(long id, String name) {
        super(id, name);
    }

    public void newBook(Book book){
        books.add(book);
        System.out.println("New book added!");
    }

    public void showBooks(){
        System.out.println(books);
    }

    @Override
    public String whoYouAre() {
        return "I'm an author.";
    }
}
