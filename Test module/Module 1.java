package lms.books;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Stand-alone test for Book Storage and Inventory Management
 * Test numbers T1 to T23 match the test table in the report (section 6.1.1).
 */
public class Module1Test {

    private static int total = 0;
    private static int passed = 0;

    private static final String[][] DATA = {
        {"500", "Java Basics", "Ali", "Programming"},
        {"300", "Data Structures", "Siti", "Programming"},
        {"700", "World History", "John", "History"},
        {"200", "Algorithms", "Mei", "Programming"},
        {"400", "Physics 101", "Raj", "Science"},
        {"600", "Novel One", "Ana", "Fiction"},
        {"800", "Novel Two", "Ben", "Fiction"}
    };

    public static void main(String[] args) {
        System.out.println("===== Member 1 tests: Book Management =====\n");

        // ---------- Normal ----------
        BookManager one = new BookManager();
        check("T1", "Add a valid book", "true",
                String.valueOf(one.addBook(book(DATA[0]))));

        BookManager m = new BookManager();   // shared by T2 to T9 and T23
        List<String> addResults = new ArrayList<>();
        for (String[] d : DATA) addResults.add(String.valueOf(m.addBook(book(d))));
        check("T2", "Add the seven test books",
                "true, true, true, true, true, true, true", String.join(", ", addResults));

        check("T3", "Display all books (insertion order, from the Linked List)",
                "500, 300, 700, 200, 400, 600, 800", isbns(m.getAllBooks()));

        check("T4", "BST in-order traversal (sorted by ISBN)",
                "200, 300, 400, 500, 600, 700, 800", isbns(m.getBooksSortedByIsbn()));

        Book b5 = m.findByIsbn("400");
        check("T5", "Search by ISBN 400 (BST)", "Physics 101", b5 == null ? "null" : b5.getTitle());

        Book b6 = m.findByTitle("algorithms");
        check("T6", "Search by title 'algorithms' (ignoring case)", "200 (Algorithms)",
                b6 == null ? "null" : b6.getIsbn() + " (" + b6.getTitle() + ")");

        boolean r7 = m.removeBook("200");
        check("T7", "Remove a leaf node (200)", "true, found afterwards: false",
                r7 + ", found afterwards: " + (m.findByIsbn("200") != null));

        boolean r8 = m.removeBook("300");
        check("T8", "Remove a node with one child (300), run after T7", "true, found afterwards: false",
                r8 + ", found afterwards: " + (m.findByIsbn("300") != null));

        boolean r9 = m.removeBook("500");
        check("T9", "Remove a node with two children, the root (500), run after T8",
                "true, BST in-order: 400, 600, 700, 800",
                r9 + ", BST in-order: " + isbns(m.getBooksSortedByIsbn()));

        // ---------- Boundary ----------
        BookManager empty = new BookManager();
        System.out.print("(display output) ");
        empty.displayAll();
        check("T10", "Display with no books (message shown above)", "0 books",
                empty.getAllBooks().size() + " books");

        check("T11", "Remove from an empty system", "false", String.valueOf(empty.removeBook("500")));

        BookManager first = new BookManager();
        boolean added12 = first.addBook(book(DATA[0]));
        check("T12", "Add the first book to an empty system", "true, count 1",
                added12 + ", count " + first.getBookCount());

        BookManager only = new BookManager();
        only.addBook(new Book("100", "Solo Book", "Zed", "Fiction", true));
        boolean r13 = only.removeBook("100");
        check("T13", "Remove the only book", "true, count 0, BST search: null",
                r13 + ", count " + only.getBookCount() + ", BST search: "
                        + (only.findByIsbn("100") == null ? "null" : "found"));

        BookManager tail = threeBooks();
        boolean r14 = tail.removeBook("30");
        boolean a14 = tail.addBook(new Book("40", "D", "x", "c", true));
        check("T14", "Remove the last book added (tail), then add again",
                "true, true, list: 10, 20, 40",
                r14 + ", " + a14 + ", list: " + isbns(tail.getAllBooks()));

        BookManager head = threeBooks();
        boolean r15 = head.removeBook("10");
        check("T15", "Remove the first book added (head)",
                "true, found afterwards: false, list: 20, 30",
                r15 + ", found afterwards: " + (head.findByIsbn("10") != null)
                        + ", list: " + isbns(head.getAllBooks()));

        // ---------- Invalid ----------
        BookManager v = new BookManager();
        for (String[] d : DATA) v.addBook(book(d));

        check("T16", "Add a duplicate ISBN (500)", "false, count 7",
                v.addBook(new Book("500", "X", "Y", "Z", true)) + ", count " + v.getBookCount());

        check("T17", "Add with an empty ISBN", "false",
                String.valueOf(v.addBook(new Book("", "X", "Y", "Z", true))));

        check("T18", "Add with an empty title, author or category", "false, false, false",
                v.addBook(new Book("901", "", "Y", "Z", true)) + ", "
                        + v.addBook(new Book("902", "X", "", "Z", true)) + ", "
                        + v.addBook(new Book("903", "X", "Y", "", true)));

        check("T19", "Add a null book", "false", String.valueOf(v.addBook(null)));

        check("T20", "Remove an ISBN that does not exist (999)", "false, count 7",
                v.removeBook("999") + ", count " + v.getBookCount());

        Book b21 = v.findByIsbn("999");
        check("T21", "Search an ISBN that does not exist (999)", "null", b21 == null ? "null" : "found");

        Book b22a = v.findByIsbn("");
        Book b22b = v.findByTitle("");
        check("T22", "Search with empty input (ISBN and title)", "null, null",
                (b22a == null ? "null" : "found") + ", " + (b22b == null ? "null" : "found"));

        // ---------- Consistency ----------
        List<String> listIsbns = new ArrayList<>();
        for (Book b : m.getAllBooks()) listIsbns.add(b.getIsbn());
        Collections.sort(listIsbns);
        String bstIsbns = isbns(m.getBooksSortedByIsbn());
        boolean same = String.join(", ", listIsbns).equals(bstIsbns);
        check("T23", "Linked List and BST agree after the removals in T7 to T9",
                "count 4, same ISBNs in both: true, removed 500 found: false",
                "count " + m.getBookCount() + ", same ISBNs in both: " + same
                        + ", removed 500 found: " + (m.findByIsbn("500") != null));

        // ---------- Summary ----------
        System.out.println("===== Summary: " + passed + " of " + total + " tests passed =====");
        System.out.println(passed == total ? "ALL TESTS PASSED" : "SOME TESTS FAILED");
    }

    /** Prints one test case with its expected and actual result, and PASS or FAIL. */
    private static void check(String id, String name, String expected, String actual) {
        total++;
        boolean ok = expected.equals(actual);
        if (ok) passed++;
        System.out.println(id + ": " + name);
        System.out.println("   Expected: " + expected);
        System.out.println("   Actual:   " + actual);
        System.out.println("   Result:   " + (ok ? "PASS" : "FAIL"));
        System.out.println();
    }

    private static Book book(String[] d) {
        return new Book(d[0], d[1], d[2], d[3], true);
    }

    private static BookManager threeBooks() {
        BookManager bm = new BookManager();
        bm.addBook(new Book("10", "A", "x", "c", true));
        bm.addBook(new Book("20", "B", "x", "c", true));
        bm.addBook(new Book("30", "C", "x", "c", true));
        return bm;
    }

    /** Joins the ISBNs of a list of books, for example "200, 300, 400". */
    private static String isbns(List<Book> books) {
        List<String> parts = new ArrayList<>();
        for (Book b : books) parts.add(b.getIsbn());
        return String.join(", ", parts);
    }
}
