import java.util.List;
import java.util.Scanner;

import lms.books.Book;
import lms.books.BookManager;
import lms.borrowing.BorrowingService;
import lms.recommendation.RecommendationService;
import lms.sorting.BookSearcher;
import lms.sorting.BookSorter;

public class Main {

    private static final Scanner input = new Scanner(System.in);

    // Module 1: Book Management
    private static final BookManager bookManager = new BookManager();

    // Module 4: Book Recommendation
    private static final RecommendationService recommender =
            new RecommendationService();

    // Module 2: Borrowing and Returning
    private static final BorrowingService borrowingService =
            new BorrowingService(bookManager, recommender);

    public static void main(String[] args) {

        int choice;

        do {
            displayMainMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    bookManagementMenu();
                    break;

                case 2:
                    borrowingMenu();
                    break;

                case 3:
                    sortingSearchingMenu();
                    break;

                case 4:
                    recommendationMenu();
                    break;

                case 5:
                    displayAllBooks();
                    break;

                case 0:
                    System.out.println("\nThank you for using LMS!");
                    break;

                default:
                    System.out.println("Invalid menu option.");
            }

        } while (choice != 0);

        input.close();
    }

    // MAIN MENU

    private static void displayMainMenu() {

        System.out.println("\n======================================");
        System.out.println("       LIBRARY MANAGEMENT SYSTEM");
        System.out.println("======================================");
        System.out.println("1. Book Management");
        System.out.println("2. Borrowing and Returning");
        System.out.println("3. Sorting and Searching");
        System.out.println("4. Book Recommendation");
        System.out.println("5. Display All Books");
        System.out.println("0. Exit");
        System.out.println("======================================");
    }

    // MODULE 1: BOOK MANAGEMENT

    private static void bookManagementMenu() {

        int choice;

        do {
            System.out.println("\n========== BOOK MANAGEMENT ==========");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book by ISBN");
            System.out.println("4. Search Book by Title");
            System.out.println("5. Display All Books");
            System.out.println("0. Back to Main Menu");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    removeBook();
                    break;

                case 3:
                    searchBookByISBN();
                    break;

                case 4:
                    searchBookByTitle();
                    break;

                case 5:
                    displayAllBooks();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid menu option.");
            }

        } while (choice != 0);
    }

    private static void addBook() {

        System.out.println("\n========== ADD BOOK ==========");

        System.out.print("Enter ISBN: ");
        String isbn = input.nextLine().trim();

        System.out.print("Enter Title: ");
        String title = input.nextLine().trim();

        System.out.print("Enter Author: ");
        String author = input.nextLine().trim();

        System.out.print("Enter Category: ");
        String category = input.nextLine().trim();

        Book book = new Book(
                isbn, title, author, category, true
        );

        if (bookManager.addBook(book)) {

            // Synchronize the new book with Module 4
            borrowingService.registerBook(book);

            System.out.println("\nBook added successfully!");

        } else {
            System.out.println("\nUnable to add book.");
            System.out.println("Please check the information or ISBN.");
        }
    }

    private static void removeBook() {

        System.out.println("\n========== REMOVE BOOK ==========");

        System.out.print("Enter ISBN to remove: ");
        String isbn = input.nextLine().trim();

        if (bookManager.removeBook(isbn)) {

            // Remove the book from recommendation graph
            borrowingService.unregisterBook(isbn);

            System.out.println("Book removed successfully!");

        } else {
            System.out.println("Book not found or invalid ISBN.");
        }
    }

    private static void searchBookByISBN() {

        System.out.println("\n========== SEARCH BY ISBN ==========");

        System.out.print("Enter ISBN: ");
        String isbn = input.nextLine().trim();

        Book book = bookManager.findByIsbn(isbn);

        if (book != null) {
            System.out.println("\nBook Found:");
            System.out.println(book);
        } else {
            System.out.println("Book not found.");
        }
    }

    private static void searchBookByTitle() {

        System.out.println("\n========== SEARCH BY TITLE ==========");

        System.out.print("Enter Title: ");
        String title = input.nextLine().trim();

        Book book = bookManager.findByTitle(title);

        if (book != null) {
            System.out.println("\nBook Found:");
            System.out.println(book);
        } else {
            System.out.println("Book not found.");
        }
    }

    // MODULE 2: BORROWING AND RETURNING

    private static void borrowingMenu() {

        int choice;

        do {
            System.out.println("\n====== BORROWING AND RETURNING ======");
            System.out.println("1. Request to Borrow Book");
            System.out.println("2. Process Next Borrowing Request");
            System.out.println("3. Return Book");
            System.out.println("4. Display Pending Requests");
            System.out.println("0. Back to Main Menu");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    requestBorrowBook();
                    break;

                case 2:
                    borrowingService.processNext();
                    break;

                case 3:
                    returnBook();
                    break;

                case 4:
                    borrowingService.displayPending();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid menu option.");
            }

        } while (choice != 0);
    }

    private static void requestBorrowBook() {

        System.out.println("\n========== BORROW BOOK ==========");

        System.out.print("Enter User ID: ");
        String userId = input.nextLine().trim();

        System.out.print("Enter Book ISBN: ");
        String isbn = input.nextLine().trim();

        borrowingService.requestBook(userId, isbn);
    }

    private static void returnBook() {

        System.out.println("\n========== RETURN BOOK ==========");

        System.out.print("Enter Book ISBN: ");
        String isbn = input.nextLine().trim();

        borrowingService.returnBook(isbn);
    }

    // MODULE 3: SORTING AND SEARCHING

    private static void sortingSearchingMenu() {

        int choice;

        do {
            System.out.println("\n====== SORTING AND SEARCHING ======");
            System.out.println("1. Insertion Sort by Title");
            System.out.println("2. Quick Sort by Title");
            System.out.println("3. Binary Search by Title");
            System.out.println("0. Back to Main Menu");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    insertionSortBooks();
                    break;

                case 2:
                    quickSortBooks();
                    break;

                case 3:
                    binarySearchBook();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid menu option.");
            }

        } while (choice != 0);
    }

    private static void insertionSortBooks() {

        System.out.println("\n========== INSERTION SORT ==========");

        List<Book> books = bookManager.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        Book[] sortedBooks = BookSorter.insertionSortByTitle(books);

        System.out.println("\nBooks Sorted by Title (Insertion Sort):");

        displaySortedBooks(sortedBooks);
    }

    private static void quickSortBooks() {

        System.out.println("\n========== QUICK SORT ==========");

        List<Book> books = bookManager.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        Book[] sortedBooks = BookSorter.quickSortByTitle(books);

        System.out.println("\nBooks Sorted by Title (Quick Sort):");

        displaySortedBooks(sortedBooks);
    }

    private static void binarySearchBook() {

        System.out.println("\n========== BINARY SEARCH ==========");

        List<Book> books = bookManager.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        // Binary Search requires sorted data
        Book[] sortedBooks = BookSorter.insertionSortByTitle(books);

        System.out.print("Enter book title to search: ");
        String title = input.nextLine().trim();

        int result = BookSearcher.binarySearchByTitle(
                sortedBooks, title
        );

        if (result != -1) {

            System.out.println("\nBook Found:");
            System.out.println(sortedBooks[result]);

        } else {
            System.out.println("Book not found.");
        }
    }

    private static void displaySortedBooks(Book[] books) {

        for (Book book : books) {
            System.out.println(book);
        }
    }

    // MODULE 4: BOOK RECOMMENDATION

    private static void recommendationMenu() {

        int choice;

        do {
            System.out.println("\n====== BOOK RECOMMENDATION ======");
            System.out.println("1. Get Book Recommendations");
            System.out.println("2. Display Graph Adjacency List");
            System.out.println("0. Back to Main Menu");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    getBookRecommendations();
                    break;

                case 2:
                    recommender.displayAdjacencyList();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid menu option.");
            }

        } while (choice != 0);
    }

    private static void getBookRecommendations() {

        System.out.println("\n========== BOOK RECOMMENDATION ==========");

        System.out.print("Enter ISBN: ");
        String isbn = input.nextLine().trim();

        recommender.displayRecommendations(isbn);
    }

    // DISPLAY ALL BOOKS

    private static void displayAllBooks() {

        System.out.println("\n========== ALL BOOK RECORDS ==========");

        if (bookManager.getBookCount() == 0) {
            System.out.println("No books in the system.");
            return;
        }

        System.out.println("Total Books: " + bookManager.getBookCount());
        bookManager.displayAll();
    }

    // INPUT VALIDATION

    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String value = input.nextLine().trim();

            try {
                return Integer.parseInt(value);

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
