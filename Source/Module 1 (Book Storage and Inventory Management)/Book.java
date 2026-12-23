package lms.books;

/** Shared book record*/
public class Book {
    private String isbn;
    private String title;
    private String author;
    private String category;
    private boolean isAvailable;

    public Book(String isbn, String title, String author, String category, boolean isAvailable) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isAvailable = isAvailable;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { this.isAvailable = available; }

    @Override
    public String toString() {
        return isbn + " | " + title + " | " + author + " | " + category
                + " | " + (isAvailable ? "Available" : "Borrowed");
    }
}
