package lms.books;

import lms.model.Book;
import java.util.List;

/**
 * Single entry point for book records. Keeps the Linked List and the BST CONSISTENT:
 * every add/remove updates BOTH structures, and checks are done first so that
 * one structure can never be changed without the other.
 */
public class BookManager {
    private final BookLinkedList list = new BookLinkedList();
    private final BookBST bst = new BookBST();

    /** Returns false if the book is invalid or the ISBN already exists. */
    public boolean addBook(Book book) {
        if (book == null || isBlank(book.getIsbn()) || isBlank(book.getTitle())
                || isBlank(book.getAuthor()) || isBlank(book.getCategory())) {
            return false;
        }
        if (bst.search(book.getIsbn()) != null) {   // duplicate ISBN
            return false;
        }
        list.add(book);
        bst.insert(book);
        return true;
    }

    /** Returns false if the ISBN is invalid or no such book exists. */
    public boolean removeBook(String isbn) {
        if (isBlank(isbn)) return false;
        if (bst.search(isbn) == null) return false;  // not found, change nothing
        list.remove(isbn);
        bst.delete(isbn);
        return true;
    }

    /** Fast lookup using the BST (key = ISBN). */
    public Book findByIsbn(String isbn) {
        if (isBlank(isbn)) return null;
        return bst.search(isbn.trim());
    }

    /** Linear search through the linked list (title, ignoring case). */
    public Book findByTitle(String title) {
        if (isBlank(title)) return null;
        return list.findByTitle(title.trim());
    }

    public List<Book> getAllBooks() {
        return list.toList();
    }

    /** Books sorted by ISBN, taken from the BST in-order traversal. */
    public List<Book> getBooksSortedByIsbn() {
        return bst.inorder();
    }

    public int getBookCount() {
        return list.size();
    }

    public void displayAll() {
        List<Book> all = getAllBooks();
        if (all.isEmpty()) {
            System.out.println("No books in the system.");
            return;
        }
        for (Book b : all) System.out.println(b);
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
