import java.util.ArrayList;
import java.util.List;

public class User {
    private String userId;
    private String name;
    List<Book> borrowedBooks;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
        borrowedBooks = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
        book.markIssued();
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
        book.markReturned();
    }

    @Override
    public String toString() {
        return "User ID: " + userId + " Username: " + name;
    }


    public void printBorrowedBooks() {
        if (borrowedBooks.isEmpty()) {
            System.out.println("No books borrowed.");
        }
        else {
            System.out.println("List of borrowed books: ");
            for (Book book : borrowedBooks) {
                System.out.println(book);
            }
        }
    }
}
