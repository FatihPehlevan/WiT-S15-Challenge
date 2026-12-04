package com.workintech.librarysystem.person;

public class Author extends Person{

    public Author(long id, String name) {
        super(id, name);
    }

    @Override
    public String whoYouAre() {
        return "I'm an author.";
    }
}
