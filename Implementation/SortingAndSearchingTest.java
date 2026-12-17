package lms.sorting;

import lms.model.Book;
import java.util.Arrays;
import java.util.List;

public class SortingAndSearchingTest {
   public static void main(String[] args) {
        List<Book> sampleBooks = Arrays.asList(
            new Book("500", "Java Basics", "Ali", "Programming"),
            new Book("300", "Data Structures", "Siti", "Programming"),
            new Book("700", "World History", "John", "History"),
            new Book("200", "Algorithms", "Mei", "Programming"),
            new Book("400", "Physics 101", "Raj", "Science"),
            new Book("600", "Novel One", "Ana", "Fiction"),
            new Book("800", "Novel Two", "Ben", "Fiction")
        );

        System.out.println("=== ORIGINAL INPUT LIST ===");
        printBooks(sampleBooks.toArray(new Book[0]));

        // 1. Insertion Sort on the same input data
        Book[] sortedByInsertion = BookSorter.insertionSortByTitle(sampleBooks);
        System.out.println("\n=== INSERTION SORT (by title asc, case-insensitive) ===");
        printBooks(sortedByInsertion);

        // 2. Quick Sort on the same input data
        Book[] sortedByQuick = BookSorter.quickSortByTitle(sampleBooks);
        System.out.println("\n=== QUICK SORT (by title asc, case-insensitive) ===");
        printBooks(sortedByQuick);

        // 3. Binary Search on sorted array (precondition satisfied)
        System.out.println("\n=== BINARY SEARCH TESTS ===");
        String foundTarget = "Physics 101";
        int foundIndex = BookSearcher.binarySearchByTitle(sortedByInsertion, foundTarget);
        System.out.println("Search \"" + foundTarget + "\" -> Index: " + foundIndex);

        String missingTarget = "Operating Systems";
        int missingIndex = BookSearcher.binarySearchByTitle(sortedByInsertion, missingTarget);
        System.out.println("Search \"" + missingTarget + "\" -> Index: " + missingIndex);

        String invalidTarget = "   ";
        int invalidIndex = BookSearcher.binarySearchByTitle(sortedByInsertion, invalidTarget);
        System.out.println("Search blank title -> Index: " + invalidIndex);
    }

    private static void printBooks(Book[] books) {
        for (int i = 0; i < books.length; i++) {
            System.out.println("[" + i + "] " + books[i].getTitle() + " (" + books[i].getIsbn() + ")");
        }
    }
}
