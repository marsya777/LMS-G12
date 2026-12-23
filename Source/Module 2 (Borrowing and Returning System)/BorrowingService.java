package lms.borrowing;

import java.util.HashSet;
import java.util.Set;
import lms.books.BookManager;
import lms.books.Book;
import lms.recommendation.RecommendationService;

/**
 * Connects the queue to the book records.
 * Decide + document your policy for an UNAVAILABLE book (e.g. reject, or keep in queue).
 */
public class BorrowingService {
    private final BookManager bookManager;
    private final RecommendationService recommender;
    private final BorrowQueue queue = new BorrowQueue();

    //track books already registered in RecommendationService
    private final Set<String> registeredBooks=new HashSet<>();

    public BorrowingService(BookManager bookManager, RecommendationService recommender) {
        this.bookManager = bookManager;
        this.recommender = recommender;

        //register existing books in recommendation graph
        syncBooksToRecommendation();
    }

    //register books from Bookmanager into recommendation graph
    private void syncBooksToRecommendation(){
        for(Book book:bookManager.getAllBooks()){
            registerBook(book);
        }
    }

    public void registerBook(Book book){
        if (book==null){
            return;
        }

        String isbn=book.getIsbn();

        if(registeredBooks.add(isbn)){
            recommender.addBook(
                book.getIsbn(),
                book.getTitle(),
                book.getAuthor(),
                book.getCategory()
            );
        }
    }

    //remove a deleted book from the recommendation graph
    public void unregisterBook(String isbn){
        registeredBooks.remove(isbn);
        recommender.removeBook(isbn);
    }

    public void requestBook(String userId, String isbn) {
        //validate input
        if (userId == null || userId.trim().isEmpty() || isbn == null || isbn.trim().isEmpty()) {
            System.out.println("Invalid request: user ID and ISBN are required.");
            return;
        }
         Book book = bookManager.findByIsbn(isbn);
        //check whether the book exist
        if (bookManager.findByIsbn(isbn) == null) {
            System.out.println("Book not found: " + isbn);
            return;
        }
        registerBook(book);

        //add request to Queue
        queue.enqueue(new BorrowRequest(userId, isbn));
        System.out.println("Request queued.");
    }

    //process next borrowing request.
    public void processNext() {
        if(queue.isEmpty()){
            System.out.println("No pending borrowing requests.");
            return;
        }
        
        BorrowRequest request=queue.dequeue();
        Book book=bookManager.findByIsbn(request.getIsbn());

        if(book==null){
            System.out.println("Book not found.");
            return;
        }

        if(book.isAvailable()){

            //update book availability
            book.setAvailable(false);
            System.out.println("\nBorrowing approved.");
            System.out.println("User ID: "+request.getUserId());
            System.out.println("Book: "+book.getTitle());

            //display recommendations for the borrowed book
            recommender.displayRecommendations(book.getIsbn());
        } else{
            System.out.println("\nBook unavailable. Request rejected..");
            System.out.println("User ID: "+request.getUserId());
            System.out.println("Book: "+book.getTitle());
        }
    }

    //return borrowed book
    public void returnBook(String isbn) {
        if(isbn==null || isbn.trim().isEmpty()){
            System.out.println("Invalid ISBN.");
            return;
        }

        Book book=bookManager.findByIsbn(isbn);

        if(book==null){
            System.out.println("Book not found.");
            return;
        }

        if(book.isAvailable()){
            System.out.println("Book is not currently borrowed.");
            return;
        }

        book.setAvailable(true);
        System.out.println("Book returned successfully: "+book.getTitle());
        
    }

    //display pending request in FIFO order
    public void displayPending() {
        if(queue.isEmpty()){
            System.out.println("No pending borrowing requests.");
            return;
        }

        System.out.println("Pending Borowwing requests:");
        for(BorrowRequest request: queue.toList()){
            System.out.println("User ID: "+request.getUserId()
                                +" | ISBN: "+request.getIsbn());
        }
    }
}
