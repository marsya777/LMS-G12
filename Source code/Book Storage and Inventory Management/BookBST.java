package lms.books;

import lms.model.Book;
import java.util.ArrayList;
import java.util.List;

/**
 * Binary Search Tree of books.
 * Key: ISBN (String). Ordering rule: using compareTo, a smaller ISBN goes to the left
 * subtree and a larger ISBN goes to the right subtree. Duplicate ISBNs are not stored.
 * Complexity: insert/search/delete O(log n) on average, O(n) worst case (unbalanced tree).
 */
public class BookBST {

    private static class TreeNode {
        Book book;
        TreeNode left;
        TreeNode right;

        TreeNode(Book book) {
            this.book = book;
        }
    }

    private TreeNode root;
    private boolean deleted;   // set by deleteNode so delete() can report success

    /** Inserts a book. A book whose ISBN already exists is ignored. */
    public void insert(Book book) {
        if (book == null) return;
        root = insertNode(root, book);
    }

    private TreeNode insertNode(TreeNode node, Book book) {
        if (node == null) return new TreeNode(book);
        int cmp = book.getIsbn().compareTo(node.book.getIsbn());
        if (cmp < 0) {
            node.left = insertNode(node.left, book);
        } else if (cmp > 0) {
            node.right = insertNode(node.right, book);
        }
        // cmp == 0: duplicate ISBN, do nothing
        return node;
    }

    /** Searches by ISBN. Returns null if not found. */
    public Book search(String isbn) {
        if (isbn == null) return null;
        TreeNode current = root;
        while (current != null) {
            int cmp = isbn.compareTo(current.book.getIsbn());
            if (cmp == 0) return current.book;
            current = (cmp < 0) ? current.left : current.right;
        }
        return null;
    }

    /** Deletes the book with this ISBN. Returns true if deleted, false if not found. */
    public boolean delete(String isbn) {
        if (isbn == null) return false;
        deleted = false;
        root = deleteNode(root, isbn);
        return deleted;
    }

    private TreeNode deleteNode(TreeNode node, String isbn) {
        if (node == null) return null;               // not found
        int cmp = isbn.compareTo(node.book.getIsbn());
        if (cmp < 0) {
            node.left = deleteNode(node.left, isbn);
        } else if (cmp > 0) {
            node.right = deleteNode(node.right, isbn);
        } else {
            deleted = true;
            // Case 1 and 2: no child, or one child
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            // Case 3: two children -> copy the in-order successor, then delete it
            TreeNode successor = findMin(node.right);
            node.book = successor.book;
            node.right = deleteNode(node.right, successor.book.getIsbn());
        }
        return node;
    }

    private TreeNode findMin(TreeNode node) {
        while (node.left != null) node = node.left;
        return node;
    }

    /** In-order traversal: returns books sorted by ISBN (ascending). */
    public List<Book> inorder() {
        List<Book> result = new ArrayList<>();
        inorderTraverse(root, result);
        return result;
    }

    private void inorderTraverse(TreeNode node, List<Book> result) {
        if (node == null) return;
        inorderTraverse(node.left, result);
        result.add(node.book);
        inorderTraverse(node.right, result);
    }

    public boolean isEmpty() {
        return root == null;
    }
}
