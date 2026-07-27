import java.util.ArrayList;
import java.util.List;

// Manages the collection of books and users, and handles issue/return logic
public class Library {
    private List<Book> books;
    private List<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    // ----- Book management -----
    public void addBook(int bookId, String title, String author) {
        if (findBookById(bookId) != null) {
            System.out.println("A book with this ID already exists.");
            return;
        }
        books.add(new Book(bookId, title, author));
        System.out.println("Book added successfully.");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("\n--- Books ---");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public Book findBookById(int bookId) {
        for (Book b : books) {
            if (b.getBookId() == bookId) {
                return b;
            }
        }
        return null;
    }

    // ----- User management -----
    public void addUser(int userId, String name) {
        if (findUserById(userId) != null) {
            System.out.println("A user with this ID already exists.");
            return;
        }
        users.add(new User(userId, name));
        System.out.println("User added successfully.");
    }

    public void viewUsers() {
        if (users.isEmpty()) {
            System.out.println("No registered users.");
            return;
        }
        System.out.println("\n--- Users ---");
        for (User u : users) {
            System.out.println(u);
        }
    }

    public User findUserById(int userId) {
        for (User u : users) {
            if (u.getUserId() == userId) {
                return u;
            }
        }
        return null;
    }

    // ----- Issue / Return -----
    public void issueBook(int bookId, int userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        if (book.isIssued()) {
            System.out.println("Book is already issued to " + book.getIssuedTo() + ".");
            return;
        }

        book.markIssued(user.getName());
        user.addIssuedBook(bookId);
        System.out.println("Book \"" + book.getTitle() + "\" issued to " + user.getName() + ".");
    }

    public void returnBook(int bookId, int userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        if (!book.isIssued() || !user.getIssuedBookIds().contains(bookId)) {
            System.out.println("This book was not issued to this user.");
            return;
        }

        book.markReturned();
        user.removeIssuedBook(bookId);
        System.out.println("Book \"" + book.getTitle() + "\" returned successfully.");
    }
}
