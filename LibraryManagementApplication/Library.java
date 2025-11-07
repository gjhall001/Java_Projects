import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        if (books.contains(book)) {
            System.out.println("Book \"" + book.getTitle() + "\" added successfully\n");
        }
        else {
            System.out.println("Book was not added.\n");
        }
    }

    public void removeBook(String isbn) {
        boolean isFound = false;
        String bookName = "";

        for (Book book : books) {
            if (book.getIsbn().equals(isbn))
            {
                isFound = true;
                bookName = book.getTitle();
                break;
            }
        }

        if (!isFound) {
            System.out.println("No book found with ISBN #" + isbn + "\n");
        }
        else {
            books.removeIf(book -> book.getIsbn().equals(isbn));
            System.out.println("Book title \"" + bookName + "\" successfully removed.\n");
        }

    }

    public List<Book> getBooks() {
        return books;
    }

    public boolean isBooksListEmpty() {
        return books.isEmpty();
    }

    public List<User> getUsers() {
        return users;
    }

    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in inventory\n");
            return;
        }
        System.out.println("===================================================================");
        for(int i = 0; i < books.size() - 1; i++) {
            System.out.println(books.get(i));
        }
        System.out.print(books.getLast());
        System.out.println("===================================================================\n");
    }

    public void showAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No registered users in the system.\n");
            return;
        }
        System.out.println("===================================================================");
        for(int i = 0; i < users.size() - 1; i++) {
            System.out.println(users.get(i));
        }
        System.out.println(users.getLast());
        System.out.println("===================================================================\n");
    }

    public void registerUser(User user) {
        users.add(user);
        if (users.contains(user)) {
            System.out.println("User added successfully.\n");
        }
        else {
            System.out.println("User was not added.\n");
        }
    }

    public Book searchForBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equals(title)) {
                return book;
            }
        }

        return null;
    }

    public Book findBookByISBN(String isbn) {
        for (Book book : books) {
           if (book.getIsbn().equals(isbn)) {
               return book;
           }
        }

        return null;
    }

    public User findUserById(String userId) {
        for (User user : users) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }

        return null;
    }

    public void issueBook(String userId, String isbn) {
        Book book = findBookByISBN(isbn);
        User user = findUserById(userId);

        if ((book == null) && (user == null)) {
            System.out.println("Invalid user ID and invalid ISBN.\n");
            return;
        }
        else if (user == null) {
            System.out.println("Invalid user ID.\n");
            return;
        }
        else if (book == null) {
            System.out.println("Invalid ISBN.\n");
            return;
        }

        if (!book.getIsAvailable()) {
            System.out.println(book.getTitle() + " is already issued.\n");
            return;
        }

        book.markIssued();
        user.borrowBook(book);
        System.out.println(book.getTitle() + " issued to " + user.getUserId() + "\n");
    }

    public void returnBook(String isbn, String userId) {
        Book book = findBookByISBN(isbn);
        User user = findUserById(userId);

        if ((user != null) && (!user.getBorrowedBooks().contains(book))) {
            System.out.println("User " + user.getUserId() + " has not borrowed " + book.getTitle() + " yet.\n");
        }
        else if ((book == null) && (user == null)) {
            System.out.println("Invalid user ID and invalid ISBN.\n");
            return;
        }
        else if (user == null) {
            System.out.println("Invalid user ID.\n");
            return;
        }
        else if (book == null) {
            System.out.println("Invalid ISBN.\n");
            return;
        }

        if (user.getBorrowedBooks().contains(book)) {
            user.returnBook(book);
            System.out.println(book.getTitle() + " returned successfully by " + user.getUserId() + ".\n");
        }
    }

    public void getAllBooksByUser(String userId) {
        User user = findUserById(userId);

        if (user == null) {
            System.out.println("Invalid user ID.\n");
            return;
        }

        List<Book> userBooks = user.getBorrowedBooks();

        System.out.println("===================================================================");
        for(int i = 0; i < userBooks.size() - 1; i++) {
            System.out.println(userBooks.get(i));
        }
        System.out.println(userBooks.getLast());
        System.out.println("===================================================================\n");
    }

}