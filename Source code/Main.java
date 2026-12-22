package lms;

import java.util.List;
import java.util.Scanner;

import lms.model.Book;
import lms.books.BookManager;
import lms.sorting.BookSorter;
import lms.sorting.BookSearcher;
import lms.recommendation.RecommendationService;

public class Main {

    private static Scanner input = new Scanner(System.in);

    private static BookManager bookManager = new BookManager();

    private static RecommendationService recommendationService =
            new RecommendationService();

    public static void main(String[] args) {

        int choice;

        do {
            displayMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    removeBook();
                    break;

                case 3:
                    displayBooks();
                    break;

                case 4:
                    searchBookByISBN();
                    break;

                case 5:
                    searchBookByTitle();
                    break;

                case 6:
                    insertionSort();
                    break;

                case 7:
                    quickSort();
                    break;

                case 8:
                    binarySearch();
                    break;

                case 9:
                    bookRecommendation();
                    break;

                case 0:
                    System.out.println(
                        "Thank you for using Library Management System."
                    );
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        input.close();
    }

    private static void displayMenu() {

        System.out.println("       LIBRARY MANAGEMENT SYSTEM");

        System.out.println("\nBOOK MANAGEMENT");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. Display All Books");
        System.out.println("4. Search Book by ISBN");
        System.out.println("5. Search Book by Title");

        System.out.println("\nSORTING AND SEARCHING");
        System.out.println("6. Insertion Sort");
        System.out.println("7. Quick Sort");
        System.out.println("8. Binary Search");

        System.out.println("\nBOOK RECOMMENDATION");
        System.out.println("9. Recommend Books");

        System.out.println("\n0. Exit");

        System.out.println("========================================");
    }

    private static void addBook() {

        System.out.println("\nADD NEW BOOK");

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

            rebuildRecommendationService();

            System.out.println("Book added successfully.");

        } else {
            System.out.println(
                "Unable to add book. Invalid information or duplicate ISBN."
            );
        }
    }

    private static void removeBook() {

        System.out.print("\nEnter ISBN to remove: ");
        String isbn = input.nextLine().trim();

        if (bookManager.removeBook(isbn)) {

            rebuildRecommendationService();

            System.out.println("Book removed successfully.");

        } else {
            System.out.println("Book not found.");
        }
    }

    private static void displayBooks() {

        System.out.println("\nALL BOOK RECORDS");

        bookManager.displayAll();
    }

    private static void searchBookByISBN() {

        System.out.print("\nEnter ISBN: ");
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

        System.out.print("\nEnter Book Title: ");
        String title = input.nextLine().trim();

        Book book = bookManager.findByTitle(title);

        if (book != null) {
            System.out.println("\nBook Found:");
            System.out.println(book);
        } else {
            System.out.println("Book not found.");
        }
    }

    private static void insertionSort() {

        List<Book> books = bookManager.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books available for sorting.");
            return;
        }

        Book[] sortedBooks =
                BookSorter.insertionSortByTitle(books);

        System.out.println("\nINSERTION SORT RESULT");

        displaySortedBooks(sortedBooks);
    }

    private static void quickSort() {

        List<Book> books = bookManager.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books available for sorting.");
            return;
        }

        Book[] sortedBooks =
                BookSorter.quickSortByTitle(books);

        System.out.println("\nQUICK SORT RESULT");

        displaySortedBooks(sortedBooks);
    }

    private static void displaySortedBooks(Book[] books) {

        for (Book book : books) {

            System.out.println(
                book.getIsbn() + " | "
                + book.getTitle() + " | "
                + book.getAuthor() + " | "
                + book.getCategory()
            );
        }
    }

    private static void binarySearch() {

        List<Book> books = bookManager.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        Book[] sortedBooks =
                BookSorter.insertionSortByTitle(books);

        System.out.print("\nEnter Book Title to Search: ");
        String title = input.nextLine().trim();

        int index = BookSearcher.binarySearchByTitle(
                sortedBooks, title
        );

        if (index != -1) {

            System.out.println("\nBook Found:");
            System.out.println(sortedBooks[index]);

        } else {
            System.out.println("Book not found.");
        }
    }

    private static void bookRecommendation() {

        System.out.println("\nBOOK RECOMMENDATION");

        System.out.print("Enter ISBN of selected book: ");
        String isbn = input.nextLine().trim();

        recommendationService.displayRecommendations(isbn);
    }

    private static void rebuildRecommendationService() {

        recommendationService =
                new RecommendationService();

        for (Book book : bookManager.getAllBooks()) {

            recommendationService.addBook(
                    book.getIsbn(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getCategory()
            );
        }
    }

   
    private static int readInt(String message) {

        System.out.print(message);

        String value = input.nextLine();

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

