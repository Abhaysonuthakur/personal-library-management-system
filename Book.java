/**
 * Book class represents a book in the library system
 * Contains book details and status information
 */
public class Book {
    private int id;
    private String title;
    private String author;
    private String genre;
    private boolean isIssued;
    private String issuedTo;

    // Constructor
    public Book(int id, String title, String author, String genre) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isIssued = false;
        this.issuedTo = "";
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void setIssued(boolean issued) {
        isIssued = issued;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    public void setIssuedTo(String issuedTo) {
        this.issuedTo = issuedTo;
    }

    // Display book information
    @Override
    public String toString() {
        String status = isIssued ? "Issued to: " + issuedTo : "Available";
        return "ID: " + id + " | Title: " + title + " | Author: " + author + 
               " | Genre: " + genre + " | Status: " + status;
    }
}