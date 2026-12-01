package com.workintech.librarysystem.library;

import com.workintech.librarysystem.book.Book;
import com.workintech.librarysystem.enums.BookCategory;
import com.workintech.librarysystem.person.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private final Map<Long, Book> books = new HashMap<>();
    private final Map<Long, Reader> readers = new HashMap<>();
    private final Map<Long, Loan> loans = new HashMap<>();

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
        } else System.out.println("Book added.");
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
        Book book = books.get(id);
        if (book == null) {
            System.out.println("No book with this id.");
        }
        return book;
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
            if (book.getAuthor().equalsIgnoreCase(author)){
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
        } else System.out.println("Reader added.");
    }

    public Reader findReader(long id){
        Reader reader = readers.get(id);
        if (reader == null) {
            System.out.println("No reader with this id.");
        }
        return reader;
    }

    boolean addLoan(Loan loan){
        if (loan == null){
            return false;
        }
        return loans.putIfAbsent(loan.getBook().getBookID(), loan) == null;
    }

    Loan removeLoan(long bookID){
        return loans.remove(bookID);
    }

    boolean isAvailable(Book book) {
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
