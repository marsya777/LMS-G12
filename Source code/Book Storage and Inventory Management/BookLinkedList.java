package lms.books;

import lms.model.Book;
import java.util.ArrayList;
import java.util.List;

/**
 * Singly linked list with head and tail pointers.
 * Role: stores every book in insertion order (used for display and as input to sorting).
 * Complexity: add O(1) (tail pointer), remove O(n), find O(n), toList O(n).
 */
public class BookLinkedList {

    private static class Node {
        Book data;
        Node next;

        Node(Book data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    /** Adds a book at the end of the list. */
    public void add(Book book) {
        if (book == null) return;
        Node newNode = new Node(book);
        if (head == null) {          // empty list
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    /** Removes the book with this ISBN. Returns true if removed, false if not found. */
    public boolean remove(String isbn) {
        if (head == null || isbn == null) return false;

        // Case 1: the book is at the head
        if (head.data.getIsbn().equals(isbn)) {
            head = head.next;
            if (head == null) tail = null;   // list became empty
            size--;
            return true;
        }

        // Case 2: the book is in the middle or at the tail
        Node prev = head;
        Node current = head.next;
        while (current != null) {
            if (current.data.getIsbn().equals(isbn)) {
                prev.next = current.next;
                if (current == tail) tail = prev;
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    /** Linear search by ISBN. Returns null if not found. */
    public Book findByIsbn(String isbn) {
        if (isbn == null) return null;
        Node current = head;
        while (current != null) {
            if (current.data.getIsbn().equals(isbn)) return current.data;
            current = current.next;
        }
        return null;
    }

    /** Linear search by title, ignoring upper/lower case. Returns null if not found. */
    public Book findByTitle(String title) {
        if (title == null) return null;
        Node current = head;
        while (current != null) {
            if (current.data.getTitle().equalsIgnoreCase(title)) return current.data;
            current = current.next;
        }
        return null;
    }

    /** Returns all books in list order (other modules use this). */
    public List<Book> toList() {
        List<Book> result = new ArrayList<>();
        Node current = head;
        while (current != null) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
