import java.util.Scanner;

/**
 * Library class provides the main user interface
 * Handles menu display and user interactions
 */
public class Library {
    private LibraryManager manager;
    private Scanner scanner;

    public Library() {
        manager = new LibraryManager();
        scanner = new Scanner(System.in);
    }

    // Main menu loop
    public void run() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("    WELCOME TO PERSONAL LIBRARY MANAGEMENT SYSTEM");
        System.out.println("=".repeat(50));

        while (true) {
            displayMenu();
            int choice = getChoice();

            switch (choice) {
                case 1:
                    addNewBook();
                    break;
                case 2:
                    manager.displayAllBooks();
                    break;
                case 3:
                    manager.displayAvailableBooks();
                    break;
                case 4:
                    issueBookToUser();
                    break;
                case 5:
                    returnBookFromUser();
                    break;
                case 6:
                    searchBooksByTitle();
                    break;
                case 7:
                    searchBooksByAuthor();
                    break;
                case 8:
                    removeBookFromLibrary();
                    break;
                case 9:
                    manager.showStatistics();
                    break;
                case 0:
                    System.out.println("\nThank you for using Personal Library Management System!");
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }

            pauseForUser();
        }
    }

    // Display main menu
    private void displayMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("           MAIN MENU");
        System.out.println("=".repeat(40));
        System.out.println("1. Add New Book");
        System.out.println("2. Display All Books");
        System.out.println("3. Display Available Books");
        System.out.println("4. Issue Book");
        System.out.println("5. Return Book");
        System.out.println("6. Search by Title");
        System.out.println("7. Search by Author");
        System.out.println("8. Remove Book");
        System.out.println("9. Show Statistics");
        System.out.println("0. Exit");
        System.out.println("=".repeat(40));
        System.out.print("Enter your choice (0-9): ");
    }

    // Get user choice with error handling
    private int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1; // Invalid choice
        }
    }

    // Add new book functionality
    private void addNewBook() {
        System.out.println("\n=== ADD NEW BOOK ===");

        try {
            System.out.print("Enter Book ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter Book Title: ");
            String title = scanner.nextLine().trim();

            System.out.print("Enter Author Name: ");
            String author = scanner.nextLine().trim();

            System.out.print("Enter Genre: ");
            String genre = scanner.nextLine().trim();

            // Validate input
            if (title.isEmpty() || author.isEmpty() || genre.isEmpty()) {
                System.out.println("Error: All fields are required!");
                return;
            }

            manager.addBook(id, title, author, genre);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID!");
        }
    }

    // Issue book functionality
    private void issueBookToUser() {
        System.out.println("\n=== ISSUE BOOK ===");
        manager.displayAvailableBooks();

        try {
            System.out.print("Enter Book ID to issue: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter User Name: ");
            String userName = scanner.nextLine().trim();

            if (userName.isEmpty()) {
                System.out.println("Error: User name is required!");
                return;
            }

            manager.issueBook(id, userName);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID!");
        }
    }

    // Return book functionality
    private void returnBookFromUser() {
        System.out.println("\n=== RETURN BOOK ===");

        try {
            System.out.print("Enter Book ID to return: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            manager.returnBook(id);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID!");
        }
    }

    // Search by title functionality
    private void searchBooksByTitle() {
        System.out.println("\n=== SEARCH BY TITLE ===");
        System.out.print("Enter title (or part of title): ");
        String title = scanner.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Error: Please enter a title to search!");
            return;
        }

        manager.searchByTitle(title);
    }

    // Search by author functionality
    private void searchBooksByAuthor() {
        System.out.println("\n=== SEARCH BY AUTHOR ===");
        System.out.print("Enter author name (or part of name): ");
        String author = scanner.nextLine().trim();

        if (author.isEmpty()) {
            System.out.println("Error: Please enter an author name to search!");
            return;
        }

        manager.searchByAuthor(author);
    }

    // Remove book functionality
    private void removeBookFromLibrary() {
        System.out.println("\n=== REMOVE BOOK ===");
        manager.displayAllBooks();

        try {
            System.out.print("Enter Book ID to remove: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Are you sure you want to remove this book? (y/n): ");
            String confirmation = scanner.nextLine().trim().toLowerCase();

            if (confirmation.equals("y") || confirmation.equals("yes")) {
                manager.removeBook(id);
            } else {
                System.out.println("Book removal cancelled.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID!");
        }
    }

    // Pause for user to read output
    private void pauseForUser() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
}