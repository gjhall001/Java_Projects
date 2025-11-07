public class Book {
    public String title;
    public String author;
    public String isbn;
    public boolean isAvailable;

    public Book() {
        //intentionally left blank
    }

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(boolean available) {
        this.isAvailable = available;
    }

    public void markIssued() {
        isAvailable = false;
    }

    public void markReturned() {
        isAvailable = true;
    }

    @Override
    public String toString() {
        return "Title: " + title + "\nAuthor: " + author + "\nISBN: " + isbn + "\nAvailable: " + ((isAvailable) ? " Yes\n" : " No\n");
    }
}