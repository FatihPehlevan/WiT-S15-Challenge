package com.workintech.librarysystem.library;

import com.workintech.librarysystem.book.Book;
import com.workintech.librarysystem.enums.BookCategory;
import com.workintech.librarysystem.person.Author;
import com.workintech.librarysystem.person.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Library {
    private final Map<Long, Book> books = new HashMap<>();
    private final Map<Long, Reader> readers = new HashMap<>();
    private final Map<Long, Loan> loans = new HashMap<>();
    private long nextBookId = 1;
    private long nextReaderId = 1;
    private long nextAuthorId = 1;

    public long generateBookId() {
        return nextBookId++;
    }

    public long generateReaderId() {
        return nextReaderId++;
    }

    public long generateAuthorId() {
        return nextAuthorId++;
    }

    public Author findAuthorByName(String name) {
        for (Book book : books.values()) {
            if (book.getAuthor().getName().equalsIgnoreCase(name)) {
                return book.getAuthor();
            }
        }
        return null;
    }

    public Set<Author> getAuthors() {
        Set<Author> authors = new HashSet<>();
        for (Book book : books.values()) {
            authors.add(book.getAuthor());
        }
        return authors;
    }

    public List<Book> getBooks() {
        return new ArrayList<Book>(books.values());
    }

    public List<Reader> getReaders() {
        return new ArrayList<Reader>(readers.values());
    }

    public List<Loan> getLoans() {
        return new ArrayList<Loan>(loans.values());
    }

    public void newBook(Book book){
        if (book == null){
            System.out.println("Invalid entry.");
            return;
        }

        Book existing = books.putIfAbsent(book.getBookID(), book);
        if (existing != null) {
            System.out.println("Not added, id already used.");
        } else System.out.println("Book added (ID " + book.getBookID() + ").");
    }

    public void removeBook(long id) {
        if (loans.containsKey(id)) {
            System.out.println("Book on loan cannot be removed.");
            return;
        }
        Book removed = books.remove(id);
        if (removed == null) System.out.println("No book with this id.");
        else System.out.println(removed.getTitle() + " removed.");
    }

    public Book findBookById(long id) {
        return books.get(id);
    }

    public List<Book> findBooksByTitle(String name){
        List<Book> result = new ArrayList<>();
        for (Book book:books.values()){
            if (book.getTitle().equalsIgnoreCase(name)){
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> findBooksByAuthor(String author){
        List<Book> result = new ArrayList<>();
        for (Book book:books.values()){
            if (book.getAuthor().getName().equalsIgnoreCase(author)){
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> findBooksByCategory(BookCategory bookCategory){
        List<Book> result = new ArrayList<>();
        for (Book book:books.values()){
            if (book.getBookCategory() == bookCategory){
                result.add(book);
            }
        }
        return result;
    }

    public void addReader(Reader reader){
        if (reader == null){
            System.out.println("Invalid entry.");
            return;
        }

        Reader existing = readers.putIfAbsent(reader.getId(), reader);
        if (existing != null) {
            System.out.println("Not added, id already used.");
        } else System.out.println("Reader added (ID " + reader.getId() + ").");
    }

    public Reader findReader(long id){
        return readers.get(id);
    }

    void addLoan(Loan loan){
        loans.put(loan.getBook().getBookID(), loan);
    }

    Loan removeLoan(long bookID){
        return loans.remove(bookID);
    }

    boolean isBookAvailable(Book book) {
        return !loans.containsKey(book.getBookID());
    }

    int countLoansOfReader(Reader reader){
        int result = 0;

        for (Loan loan:loans.values()){
            if (loan.getReader().equals(reader)){
                result++;
            }
        }
        return result;
    }
}
