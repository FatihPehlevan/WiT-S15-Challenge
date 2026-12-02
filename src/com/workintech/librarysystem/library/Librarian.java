package com.workintech.librarysystem.library;

import com.workintech.librarysystem.book.Book;
import com.workintech.librarysystem.person.Reader;

public class Librarian {
    private final Library library;

    public Librarian(Library library){
        this.library = library;
    }

    public void issueBook(long readerID, long bookID){
        Reader reader = library.findReader(readerID);

        if(reader == null) {
            System.out.println("No reader with this id.");
            return;
        }
        if (!verifyMember(reader)) {
            System.out.println(reader.getName() + " is not a member.");
            return;
        }
        Book book = library.findBookById(bookID);
        if (book == null) {
            System.out.println("No book with this id.");
            return;
        }
        if (!library.isBookAvailable(book)) {
            System.out.println("This book is already on loan");
            return;
        }
        if (library.countLoansOfReader(reader) == reader.getMemberRecord().getMaxBookLimit()) {
            System.out.println(reader.getName() + " can't get more books.");
            return;
        }

        Loan loan = new Loan(book, reader);
        library.addLoan(loan);
        createBill(loan);

    }

    public void returnBook(long bookID){
        Loan loan = library.removeLoan(bookID);
        if (loan == null) {
            System.out.println("This book is not on loan");
            return;
        }
        System.out.print("""
            Returned: %s
            Reader: %s
            Refunded: %.2f
            """.formatted(
                loan.getBook().getTitle(),
                loan.getReader().getName(),
                loan.getBill().getAmount()));

    }

    private boolean verifyMember(Reader reader){
        return reader.getMemberRecord() != null;
    }

    private void createBill(Loan loan) {
        System.out.print("""
            Book Title: %s
            Reader: %s
            Amount: %.2f
            Issue Date: %s
            """.formatted(
                loan.getBook().getTitle(),
                loan.getReader().getName(),
                loan.getBill().getAmount(),
                loan.getBill().getIssueDate()));
    }
}
