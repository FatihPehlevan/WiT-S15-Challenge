import com.workintech.librarysystem.book.Book;
import com.workintech.librarysystem.book.Journal;
import com.workintech.librarysystem.book.Magazine;
import com.workintech.librarysystem.book.Novel;
import com.workintech.librarysystem.book.StudyBook;
import com.workintech.librarysystem.enums.BookCategory;
import com.workintech.librarysystem.library.Librarian;
import com.workintech.librarysystem.library.Library;
import com.workintech.librarysystem.library.Loan;
import com.workintech.librarysystem.member.FacultyMembership;
import com.workintech.librarysystem.member.MemberRecord;
import com.workintech.librarysystem.member.StudentMembership;
import com.workintech.librarysystem.person.Author;
import com.workintech.librarysystem.person.Reader;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();
    private static final Librarian librarian = new Librarian(library);

    public static void main(String[] args) {
        addSampleDataToLibrary();

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addBook();
                case "2" -> findBook();
                case "3" -> updateBook();
                case "4" -> removeBook();
                case "5" -> listBooksByCategory();
                case "6" -> listBooksByAuthor();
                case "7" -> addReader();
                case "8" -> borrowBook();
                case "9" -> returnBook();
                case "10" -> printBooks(library.getBooks());
                case "11" -> listLoans();
                case "0" -> {
                    System.out.println("Goodbye.");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void printMenu() {
        System.out.print("""

                ===== Library menu =====
                1. Add a book
                2. Find a book (by ID, title or author)
                3. Update a book
                4. Delete a book
                5. List books in a category
                6. List an author's books
                7. Add a reader
                8. Borrow a book
                9. Return a book
                10. List all books
                11. Show who has which book
                0. Exit
                Choice:\s""");
    }

    // Book methods

    private static void addBook() {
        BookCategory category = readCategory();
        String title = readText("Title: ");
        String authorName = readText("Author: ");
        Author author = library.findAuthorByName(authorName);
        if (author == null) author = new Author(library.generateAuthorId(), authorName);

        double price;
        while (true) {
            System.out.print("Price: ");
            try {
                price = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(price) && price >= 0) break;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Please enter a number (use . for decimals).");
        }

        int edition;
        while (true) {
            System.out.print("Edition: ");
            try {
                edition = Integer.parseInt(scanner.nextLine().trim());
                if (edition > 0) break;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Please enter a positive whole number.");
        }

        long id = library.generateBookId();
        LocalDate today = LocalDate.now();

        Book book = switch (category) {
            case JOURNAL -> new Journal(id, author, title, price, edition, today);
            case MAGAZINE -> new Magazine(id, author, title, price, edition, today);
            case STUDYBOOK -> new StudyBook(id, author, title, price, edition, today);
            case NOVEL -> new Novel(id, author, title, price, edition, today);
        };
        library.newBook(book);
    }

    private static void findBook() {
        int searchType = readOption("Search by (1. ID, 2. Title, 3. Author): ", 3);
        switch (searchType) {
            case 1 -> {
                Book book = library.findBookById(readLong("Book ID: "));
                if (book == null) System.out.println("No book with this id.");
                else book.display();
            }
            case 2 -> printBooks(library.findBooksByTitle(readText("Title: ")));
            case 3 -> printBooks(library.findBooksByAuthor(readText("Author: ")));
        }
    }

    private static void updateBook() {
        Book book = library.findBookById(readLong("Book ID: "));
        if (book == null) {
            System.out.println("No book with this id.");
            return;
        }
        book.display();
        System.out.println("Press Enter to keep the current value.");

        System.out.print("Title (" + book.getTitle() + "): ");
        String title = scanner.nextLine().trim();
        if (!title.isEmpty()) book.setName(title);

        System.out.print("Author (" + book.getAuthor().getName() + "): ");
        String authorName = scanner.nextLine().trim();
        if (!authorName.isEmpty()) {
            Author author = library.findAuthorByName(authorName);
            if (author == null) author = new Author(library.generateAuthorId(), authorName);
            book.setAuthor(author);
        }

        while (true) {
            System.out.print("Price (" + book.getPrice() + "): ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) break;
            try {
                double price = Double.parseDouble(input);
                if (Double.isFinite(price) && price >= 0) {
                    book.setPrice(price);
                    break;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Please enter a number (use . for decimals), or press Enter to keep it.");
        }

        while (true) {
            System.out.print("Edition (" + book.getEdition() + "): ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) break;
            try {
                int edition = Integer.parseInt(input);
                if (edition > 0) {
                    book.setEdition(edition);
                    break;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Please enter a positive whole number, or press Enter to keep it.");
        }

        System.out.println("Book updated:");
        book.display();
    }

    private static void removeBook() {
        library.removeBook(readLong("Book ID: "));
    }

    private static void listBooksByCategory() {
        printBooks(library.findBooksByCategory(readCategory()));
    }

    private static void listBooksByAuthor() {
        System.out.println("Authors in the library:");
        for (Author author : library.getAuthors()) {
            System.out.println("- " + author.getName());
        }
        printBooks(library.findBooksByAuthor(readText("Author: ")));
    }

    private static void printBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        for (Book book : books) {
            book.display();
        }
    }

    // Reader method

    private static void addReader() {
        String name = readText("Name: ");
        int type = readOption("Membership (1. Student, 2. Faculty): ", 2);
        String address = readText("Address: ");
        String phone = readText("Phone: ");

        MemberRecord memberRecord;
        if (type == 1) memberRecord = new StudentMembership(LocalDate.now(), address, phone);
        else memberRecord = new FacultyMembership(LocalDate.now(), address, phone);

        library.addReader(new Reader(library.generateReaderId(), name, memberRecord));
    }

    // Loan methods

    private static void borrowBook() {
        long readerId = readLong("Reader ID: ");
        long bookId = readLong("Book ID: ");
        librarian.issueBook(readerId, bookId);
    }

    private static void returnBook() {
        librarian.returnBook(readLong("Book ID: "));
    }

    private static void listLoans() {
        List<Loan> loans = library.getLoans();
        if (loans.isEmpty()) {
            System.out.println("No books are on loan.");
            return;
        }
        for (Loan loan : loans) {
            System.out.printf("%s (book ID %d) -> %s (reader ID %d)%n",
                    loan.getBook().getTitle(), loan.getBook().getBookID(),
                    loan.getReader().getName(), loan.getReader().getId());
        }
    }


    // Input helper methods

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("This field can't be empty.");
        }
    }

    private static long readLong(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                long value = Long.parseLong(scanner.nextLine().trim());
                if (value > 0) return value;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Please enter a positive whole number.");
        }
    }

    private static int readOption(String prompt, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= 1 && value <= max) return value;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Please choose between 1 and " + max + ".");
        }
    }

    private static BookCategory readCategory() {
        BookCategory[] categories = BookCategory.values();
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }
        return categories[readOption("Category: ", categories.length) - 1];
    }


    private static void addSampleDataToLibrary() {
        System.out.println("Loading sample data...");
        Author herbert = new Author(library.generateAuthorId(), "Frank Herbert");
        Author orwell = new Author(library.generateAuthorId(), "George Orwell");
        Author martin = new Author(library.generateAuthorId(), "Robert C. Martin");
        Author bloch = new Author(library.generateAuthorId(), "Joshua Bloch");
        Author natGeo = new Author(library.generateAuthorId(), "National Geographic Society");
        Author springer = new Author(library.generateAuthorId(), "Springer Nature");

        library.newBook(new Novel(library.generateBookId(), herbert, "Dune", 25.50, 2, LocalDate.of(2024, 3, 15)));
        library.newBook(new Novel(library.generateBookId(), orwell, "1984", 18.00, 1, LocalDate.of(2023, 11, 2)));
        library.newBook(new Novel(library.generateBookId(), orwell, "Animal Farm", 12.00, 3, LocalDate.of(2023, 11, 2)));
        library.newBook(new StudyBook(library.generateBookId(), martin, "Clean Code", 40.00, 1, LocalDate.of(2025, 1, 20)));
        library.newBook(new StudyBook(library.generateBookId(), bloch, "Effective Java", 45.00, 3, LocalDate.of(2025, 1, 20)));
        library.newBook(new Magazine(library.generateBookId(), natGeo, "National Geographic", 8.00, 1, LocalDate.of(2026, 10, 1)));
        library.newBook(new Journal(library.generateBookId(), springer, "Nature", 15.00, 1, LocalDate.of(2026, 9, 5)));

        library.addReader(new Reader(library.generateReaderId(), "Ayse Yilmaz",
                new StudentMembership(LocalDate.of(2025, 9, 1), "Besiktas, Istanbul", "0532 000 00 01")));
        library.addReader(new Reader(library.generateReaderId(), "Mehmet Kaya",
                new FacultyMembership(LocalDate.of(2020, 2, 10), "Kadikoy, Istanbul", "0532 000 00 02")));
        library.addReader(new Reader(library.generateReaderId(), "Ali Demir", null));
    }
}
