import java.util.ArrayList;
import java.util.List;

// Represents a library user/member
public class User {
    private int userId;
    private String name;
    private List<Integer> issuedBookIds;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
        this.issuedBookIds = new ArrayList<>();
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public List<Integer> getIssuedBookIds() {
        return issuedBookIds;
    }

    public void addIssuedBook(int bookId) {
        issuedBookIds.add(bookId);
    }

    public void removeIssuedBook(int bookId) {
        issuedBookIds.remove(Integer.valueOf(bookId));
    }

    @Override
    public String toString() {
        return String.format("User ID: %-4d Name: %-15s Books Issued: %d",
                userId, name, issuedBookIds.size());
    }
}
