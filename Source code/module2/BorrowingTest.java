public class BorrowingTest {

    public static void main(String[] args) {

        // Initialize objects
        BorrowQueue queue = new BorrowQueue();
        BookManager bookManager = new BookManager();
        RecommendationService recommender = new RecommendationService();

        BorrowingService service =
                new BorrowingService(bookManager, recommender);

        // =====================================
        // CREATE TEST DATA
        // =====================================

        Book book1 = new Book("500", "Java Basics", "Ali", "Programming");
        Book book2 = new Book("300", "Data Structures", "Siti", "Programming");
        Book book3 = new Book("700", "World History", "John", "History");
        Book book4 = new Book("200", "Algorithms", "Mei", "Programming");
        Book book5 = new Book("400", "Physics 101", "Raj", "Science");
        Book book6 = new Book("600", "Novel One", "Ana", "Fiction");
        Book book7 = new Book("800", "Novel Two", "Ben", "Fiction");

        // Add books to BookManager
        bookManager.addBook(book1);
        bookManager.addBook(book2);
        bookManager.addBook(book3);
        bookManager.addBook(book4);
        bookManager.addBook(book5);
        bookManager.addBook(book6);
        bookManager.addBook(book7);

        System.out.println("===== BORROWING SYSTEM TEST =====");

        // =====================================
        // PART 1: BORROW QUEUE TEST
        // =====================================

        System.out.println("\n===== BORROW QUEUE TEST =====");

        // Test 1: Check empty queue
        System.out.println("\nTest 1: isEmpty()");
        System.out.println("Expected: true");
        System.out.println("Actual: " + queue.isEmpty());

        // Test 2: Enqueue borrowing requests
        System.out.println("\nTest 2: enqueue()");

        queue.enqueue(new BorrowRequest("U001", "500"));
        queue.enqueue(new BorrowRequest("U002", "300"));
        queue.enqueue(new BorrowRequest("U003", "700"));

        System.out.println("Expected: 3 requests");
        System.out.println("Actual: " + queue.toList().size());

        // Test 3: Peek first request
        System.out.println("\nTest 3: peek()");
        System.out.println("Expected: User U001 -> ISBN 500");
        System.out.println("Actual: " + queue.peek());

        // Test 4: Display queue
        System.out.println("\nTest 4: toList()");

        for (BorrowRequest request : queue.toList()) {
            System.out.println(request);
        }

        // Test 5: Dequeue requests (FIFO)
        System.out.println("\nTest 5: dequeue()");

        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());

        // Test 6: Check empty queue
        System.out.println("\nTest 6: Empty Queue");

        System.out.println("isEmpty: " + queue.isEmpty());
        System.out.println("dequeue: " + queue.dequeue());


        // =====================================
        // PART 2: BORROWING SERVICE TEST
        // =====================================

        System.out.println("\n===== BORROWING SERVICE TEST =====");

        // Test 7: Request books
        System.out.println("\nTest 7: requestBook()");

        service.requestBook("U001", "500");
        service.requestBook("U002", "300");
        service.requestBook("U003", "700");
        service.requestBook("U004", "200");
        service.requestBook("U005", "400");

        // Test 8: Display pending requests
        System.out.println("\nTest 8: displayPending()");

        service.displayPending();

        // Test 9: Process requests (FIFO)
        System.out.println("\nTest 9: processNext()");

        service.processNext();
        service.processNext();
        service.processNext();
        service.processNext();
        service.processNext();

        // Test 10: Check book availability
        System.out.println("\nTest 10: Book Availability");

        System.out.println("Java Basics: " + book1.isAvailable());
        System.out.println("Data Structures: " + book2.isAvailable());
        System.out.println("World History: " + book3.isAvailable());
        System.out.println("Algorithms: " + book4.isAvailable());
        System.out.println("Physics 101: " + book5.isAvailable());

        // Test 11: Return book
        System.out.println("\nTest 11: returnBook()");

        service.returnBook("500");

        System.out.println("Java Basics after return: "
                + book1.isAvailable());

        // Test 12: Request unavailable book
        System.out.println("\nTest 12: Unavailable Book");

        service.requestBook("U006", "300");
        service.processNext();

        // Test 13: Invalid request
        System.out.println("\nTest 13: Invalid Request");

        service.requestBook("", "500");
        service.requestBook("U007", "999");

        // Test 14: Return invalid ISBN
        System.out.println("\nTest 14: Invalid ISBN");

        service.returnBook("999");

        // Test 15: Empty borrowing queue
        System.out.println("\nTest 15: Empty Borrowing Queue");

        service.processNext();
        service.displayPending();

        System.out.println("\n===== ALL TESTS COMPLETED =====");
    }
}