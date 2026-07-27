// Represents a single book in the library
public class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean issued;
    private String issuedTo; // username of the person who issued it, if any

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false;
        this.issuedTo = null;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return issued;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    public void markIssued(String username) {
        this.issued = true;
        this.issuedTo = username;
    }

    public void markReturned() {
        this.issued = false;
        this.issuedTo = null;
    }

    @Override
    public String toString() {
        String status = issued ? "Issued to " + issuedTo : "Available";
        return String.format("ID: %-4d Title: %-20s Author: %-15s Status: %s",
                bookId, title, author, status);
    }
}
