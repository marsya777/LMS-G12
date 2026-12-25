/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lms;

import java.util.List;

public class module2Test {

    public static void main(String[] args) {
        // ===== BORROW QUEUE TEST =====
        System.out.println("===== BORROW QUEUE TEST =====\n");

        BorrowQueue queue = new BorrowQueue();

        System.out.println("Test 1: isEmpty()");
        System.out.println("Expected: true");
        System.out.println("Actual: " + queue.isEmpty() + "\n");

        BorrowRequest r1 = new BorrowRequest("U001", "500");
        BorrowRequest r2 = new BorrowRequest("U002", "300");
        BorrowRequest r3 = new BorrowRequest("U003", "700");

        queue.enqueue(r1);
        queue.enqueue(r2);
        queue.enqueue(r3);

        List<BorrowRequest> queuedList = queue.toList();
        System.out.println("Test 2: enqueue()");
        System.out.println("Expected: 3 requests");
        System.out.println("Actual: " + queuedList.size() + "\n");

        System.out.println("Test 3: peek()");
        System.out.println("Expected: User U001 -> ISBN 500");
        System.out.println("Actual: " + queue.peek() + "\n");

        System.out.println("Test 4: toList()");
        for (BorrowRequest req : queuedList) {
            System.out.println(req);
        }
        System.out.println();

        System.out.println("Test 5: dequeue()");
        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue() + "\n");

        System.out.println("Test 6: Empty Queue");
        System.out.println("isEmpty: " + queue.isEmpty());
        System.out.println("dequeue: " + queue.dequeue() + "\n");

        // ===== BORROWING SERVICE TEST =====
        System.out.println("===== BORROWING SERVICE TEST =====\n");

        BookManager bookManager = createSeededBookManager();
        RecommendationService recommender = new RecommendationService();
        BorrowingService service = new BorrowingService(bookManager, recommender);

        System.out.println("Test 7: requestBook()");
        service.requestBook("U001", "500");
        service.requestBook("U002", "300");
        service.requestBook("U003", "700");
        service.requestBook("U004", "200");
        service.requestBook("U005", "400");
        System.out.println();

        System.out.println("Test 8: displayPending()");
        service.displayPending();
        System.out.println();

        System.out.println("Test 9: processNext()");
        service.processNext();
        service.processNext();
        service.processNext();
        service.processNext();
        service.processNext();

        System.out.println("Test 10: Book Availability");
        System.out.println("Java Basics: " + bookManager.findByIsbn("500").isAvailable());
        System.out.println("Data Structures: " + bookManager.findByIsbn("300").isAvailable());
        System.out.println("World History: " + bookManager.findByIsbn("700").isAvailable());
        System.out.println("Algorithms: " + bookManager.findByIsbn("200").isAvailable());
        System.out.println("Physics 101: " + bookManager.findByIsbn("400").isAvailable() + "\n");

        System.out.println("Test 11: returnBook()");
        service.returnBook("500");
        System.out.println("Java Basics after return: " + bookManager.findByIsbn("500").isAvailable() + "\n");

        System.out.println("Test 12: Unavailable Book");
        service.requestBook("U006", "300");
        service.processNext();
        System.out.println();

        System.out.println("Test 13: Invalid Request");
        service.requestBook("", "500");
        service.requestBook("U006", "999");
        System.out.println();

        System.out.println("Test 14: Invalid ISBN");
        service.returnBook("999");
        System.out.println();

        System.out.println("Test 15: Empty Borrowing Queue");
        service.processNext();
        service.processNext();
        System.out.println();

        System.out.println("===== ALL TESTS COMPLETED =====");
    }

    private static BookManager createSeededBookManager() {
        BookManager manager = new BookManager();
        manager.addBook(new Book("500", "Java Basics", "Ali", "Programming", true));
        manager.addBook(new Book("300", "Data Structures", "Siti", "Programming", true));
        manager.addBook(new Book("700", "World History", "John", "History", true));
        manager.addBook(new Book("200", "Algorithms", "Mei", "Programming", true));
        manager.addBook(new Book("400", "Physics 101", "Raj", "Science", true));
        manager.addBook(new Book("600", "Novel One", "Ana", "Fiction", true));
        manager.addBook(new Book("800", "Novel Two", "Ben", "Fiction", true));
        return manager;
    }
}
   
    
 
