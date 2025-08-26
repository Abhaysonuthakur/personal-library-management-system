/**
 * Main class - Entry point for the Personal Library Management System
 * This class starts the application and handles any initialization
 * 
 * @author Your Name
 * @version 1.0
 * @since 2025
 */
public class Main {

    /**
     * Main method - Application entry point
     * @param args Command line arguments (not used in this application)
     */
    public static void main(String[] args) {
        try {
            // Create and start the library system
            Library library = new Library();
            library.run();

        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            System.err.println("Please contact the system administrator.");
            e.printStackTrace();
        }
    }
}