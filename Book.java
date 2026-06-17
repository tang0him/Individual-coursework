public class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean available;

    // Constructor 1 - minimal (author defaults to Unknown)
    public Book(String isbn, String title) {
        this.isbn      = isbn;
        this.title     = title;
        this.author    = "Unknown";
        this.available = true;
    }

    // Constructor 2 - overloaded with author
    public Book(String isbn, String title, String author) {
        this.isbn      = isbn;
        this.title     = title;
        this.author    = author;
        this.available = true;
    }

    public String  getIsbn()               { return isbn; }
    public String  getTitle()              { return title; }
    public String  getAuthor()             { return author; }
    public boolean isAvailable()           { return available; }
    public void    setAvailable(boolean b) { this.available = b; }

    @Override
    public String toString() {
        return String.format("[Book: %s | %s by %s | %s]",
            isbn, title, author, available ? "Available" : "On Loan");
    }
}
