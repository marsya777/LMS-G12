package lms.borrowing;

/** One borrowing request waiting in the queue. */
public class BorrowRequest {
    private String userId;
    private String isbn;

    public BorrowRequest(String userId, String isbn) {
        this.userId = userId;
        this.isbn = isbn;
    }

    public String getUserId() { return userId; }
    public String getIsbn() { return isbn; }

    @Override
    public String toString() { return "User " + userId + " -> ISBN " + isbn; }
}
