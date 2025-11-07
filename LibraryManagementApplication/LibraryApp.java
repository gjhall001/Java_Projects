import java.util.InputMismatchException;
import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Library mainLibrary = new Library();
        mainLibrary.addBook(new Book("To Kill a Mockingbird", "Harper Lee", "9780061120084"));
        mainLibrary.addBook(new Book("1984", "George Orwell", "9780452284234"));
        mainLibrary.addBook(new Book("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565"));
        mainLibrary.addBook(new Book("Pride and Prejudice", "Jane Austen", "9781853260001"));
        mainLibrary.addBook(new Book("The Catcher in the Rye", "J.D. Salinger", "9780316769480"));

        int selection = 0;
        do {
            try {
                String menu = """
                        1. Add Book
                        2. Remove Book
                        3. Register User
                        4. Issue Book
                        5. Return Book
                        6. Search Book By Title
                        7. View All Books
                        8. View All Users
                        9. View All Borrowed Books By User
                        10. Exit
                        """;
                System.out.println("Welcome to the Library System");
                System.out.print(menu);

                System.out.print("Enter Selection: ");

                selection = input.nextInt();
                //used to consume the leftover newline character
                input.nextLine();

                //print new line
                System.out.println();

                switch (selection) {
                    case 1:
                        System.out.print("Enter book's title: \n");
                        String title = input.nextLine();
                        System.out.print("Enter author's name: \n");
                        String author = input.nextLine();
                        System.out.print("Enter book's ISBN: \n");
                        String isbn = input.nextLine();
                        mainLibrary.addBook(new Book(title, author, isbn));
                        break;
                    case 2:
                        if (mainLibrary.isBooksListEmpty()) {
                            System.out.println("No books in inventory.\n");
                        } else {
                            System.out.println("Please enter book's ISBN: ");
                            String bookIsbn = input.nextLine();
                            mainLibrary.removeBook(bookIsbn);
                        }
                        break;
                    case 3:
                        System.out.print("Enter desired user ID #: ");
                        String userID = input.nextLine();
                        System.out.print("Enter desired username: ");
                        String userName = input.nextLine();
                        mainLibrary.registerUser(new User(userID, userName));
                        break;
                    case 4:
                        System.out.print("In order to borrow a book, please enter user ID: ");
                        String borrowUserId = input.nextLine();
                        System.out.print("Please enter the book's ISBN: ");
                        String borrowISBN = input.nextLine();
                        mainLibrary.issueBook(borrowUserId, borrowISBN);
                        break;
                    case 5:
                        System.out.print("In order to return a book, please enter user ID: ");
                        String returnUserId = input.nextLine();
                        System.out.print("Please enter the book's ISBN: ");
                        String returnISBN = input.nextLine();
                        mainLibrary.returnBook(returnISBN, returnUserId);
                        break;
                    case 6:
                        System.out.print("Please enter the book's title: ");
                        String searchTitle = input.nextLine();
                        Book searchBook = mainLibrary.searchForBookByTitle(searchTitle);
                        if (searchBook == null) {
                            System.out.println("Book not found.\n");
                        } else {
                            System.out.println(searchBook);
                        }
                        break;
                    case 7:
                        mainLibrary.showAllBooks();
                        break;
                    case 8:
                        mainLibrary.showAllUsers();
                        break;
                    case 9:
                        System.out.print("Please enter user ID: ");
                        String userIdForBorrowedBooks = input.nextLine();
                        mainLibrary.getAllBooksByUser(userIdForBorrowedBooks);
                        break;
                    case 10:
                        break;
                    default:
                        System.out.println("Incorrect input. Please select again.\n");

                }
            }
            catch (InputMismatchException e) {
                System.out.println("Incorrect input, please try again.\n");
                input.nextLine();
            }
        } while (selection != 10);

        System.out.println("Good-bye!");
    }
}