import java.util.*;
import java.io.*;

/**
 * LibraryManager class handles all library operations
 * Manages book collection, issuing, returning, and searching
 */
public class LibraryManager {
    private List<Book> books;
    private static final String DATA_FILE = "library_data.txt";

    public LibraryManager() {
        books = new ArrayList<>();
        loadBooksFromFile();
    }

    // Add a new book to the library
    public void addBook(int id, String title, String author, String genre) {
        // Check if book ID already exists
        for (Book book : books) {
            if (book.getId() == id) {
                System.out.println("Error: Book with ID " + id + " already exists!");
                return;
            }
        }

        Book newBook = new Book(id, title, author, genre);
        books.add(newBook);
        saveBooksToFile();
        System.out.println("Book added successfully: " + title);
    }

    // Display all books
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }

        System.out.println("\n=== LIBRARY BOOKS ===");
        System.out.println("-".repeat(80));
        for (Book book : books) {
            System.out.println(book);
        }
        System.out.println("-".repeat(80));
        System.out.println("Total books: " + books.size());
    }

    // Display only available books
    public void displayAvailableBooks() {
        System.out.println("\n=== AVAILABLE BOOKS ===");
        System.out.println("-".repeat(80));
        boolean hasAvailable = false;

        for (Book book : books) {
            if (!book.isIssued()) {
                System.out.println(book);
                hasAvailable = true;
            }
        }

        if (!hasAvailable) {
            System.out.println("No books available for issue.");
        }
        System.out.println("-".repeat(80));
    }

    // Issue a book to a user
    public void issueBook(int id, String userName) {
        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Error: Book with ID " + id + " not found!");
            return;
        }

        if (book.isIssued()) {
            System.out.println("Error: Book is already issued to " + book.getIssuedTo());
            return;
        }

        book.setIssued(true);
        book.setIssuedTo(userName);
        saveBooksToFile();
        System.out.println("Book issued successfully to " + userName);
        System.out.println("Book: " + book.getTitle() + " by " + book.getAuthor());
    }

    // Return a book
    public void returnBook(int id) {
        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Error: Book with ID " + id + " not found!");
            return;
        }

        if (!book.isIssued()) {
            System.out.println("Error: Book is not issued!");
            return;
        }

        String previousUser = book.getIssuedTo();
        book.setIssued(false);
        book.setIssuedTo("");
        saveBooksToFile();
        System.out.println("Book returned successfully by " + previousUser);
        System.out.println("Book: " + book.getTitle() + " is now available");
    }

    // Search books by title
    public void searchByTitle(String title) {
        System.out.println("\n=== SEARCH RESULTS (Title: " + title + ") ===");
        System.out.println("-".repeat(80));
        boolean found = false;

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found with title containing: " + title);
        }
        System.out.println("-".repeat(80));
    }

    // Search books by author
    public void searchByAuthor(String author) {
        System.out.println("\n=== SEARCH RESULTS (Author: " + author + ") ===");
        System.out.println("-".repeat(80));
        boolean found = false;

        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found by author: " + author);
        }
        System.out.println("-".repeat(80));
    }

    // Remove a book from library
    public void removeBook(int id) {
        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Error: Book with ID " + id + " not found!");
            return;
        }

        if (book.isIssued()) {
            System.out.println("Error: Cannot remove book that is currently issued!");
            return;
        }

        books.remove(book);
        saveBooksToFile();
        System.out.println("Book removed successfully: " + book.getTitle());
    }

    // Helper method to find book by ID
    private Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    // Save books data to file
    private void saveBooksToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE))) {
            for (Book book : books) {
                writer.println(book.getId() + "," + book.getTitle() + "," + 
                             book.getAuthor() + "," + book.getGenre() + "," + 
                             book.isIssued() + "," + book.getIssuedTo());
            }
        } catch (IOException e) {
            System.out.println("Error saving data to file: " + e.getMessage());
        }
    }

    // Load books data from file
    private void loadBooksFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return; // No data file exists yet
        }

        try (Scanner scanner = new Scanner(new FileReader(DATA_FILE))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");

                if (parts.length >= 4) {
                    int id = Integer.parseInt(parts[0]);
                    String title = parts[1];
                    String author = parts[2];
                    String genre = parts[3];
                    boolean isIssued = parts.length > 4 ? Boolean.parseBoolean(parts[4]) : false;
                    String issuedTo = parts.length > 5 ? parts[5] : "";

                    Book book = new Book(id, title, author, genre);
                    book.setIssued(isIssued);
                    book.setIssuedTo(issuedTo);
                    books.add(book);
                }
            }
            System.out.println("Loaded " + books.size() + " books from database.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading data from file: " + e.getMessage());
        }
    }

    // Get library statistics
    public void showStatistics() {
        int totalBooks = books.size();
        int availableBooks = 0;
        int issuedBooks = 0;

        for (Book book : books) {
            if (book.isIssued()) {
                issuedBooks++;
            } else {
                availableBooks++;
            }
        }

        System.out.println("\n=== LIBRARY STATISTICS ===");
        System.out.println("-".repeat(30));
        System.out.println("Total Books: " + totalBooks);
        System.out.println("Available Books: " + availableBooks);
        System.out.println("Issued Books: " + issuedBooks);
        System.out.println("-".repeat(30));
    }
}