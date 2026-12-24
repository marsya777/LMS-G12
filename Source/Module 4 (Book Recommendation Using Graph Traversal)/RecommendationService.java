package lms.recommendation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RecommendationService {

    // Store book information
    static class BookInfo {
        String isbn;
        String title;
        String author;
        String category;

        BookInfo(String isbn, String title,
                 String author, String category) {
            this.isbn = isbn;
            this.title = title;
            this.author = author;
            this.category = category;
        }

        String getVertex() {
            return "BOOK_" + isbn;
        }
    }

    // Graph (adjacency list and BFS are in BookGraph)
    private BookGraph graph = new BookGraph();

    private Map<String, BookInfo> books =
            new LinkedHashMap<>();

    // Add Vertex
    public void addVertex(String vertex) {
        graph.addVertex(vertex);
    }

    // Add Edge
    public void addEdge(String from, String to) {
        graph.addEdge(from, to);
    }

    // Add Book
    public void addBook(String isbn, String title,
                        String author, String category) {

        if (isbn == null || isbn.trim().isEmpty()
                || title == null || title.trim().isEmpty()
                || author == null || author.trim().isEmpty()
                || category == null || category.trim().isEmpty()) {
            System.out.println("Invalid book information.");
            return;
        }

        isbn = isbn.trim();

        if (books.containsKey(isbn)) {
            System.out.println("Duplicate ISBN: " + isbn);
            return;
        }

        BookInfo book = new BookInfo(
                isbn, title, author, category
        );

        books.put(isbn, book);

        addEdge(
                book.getVertex(),
                "CATEGORY_" + category
        );
    }

    // Remove Book (keeps the graph in step when a book record is removed)
    public void removeBook(String isbn) {
        BookInfo book = books.remove(isbn);
        if (book == null) {
            return;
        }
        graph.removeVertex(book.getVertex());
    }

    // BFS Traversal
    private List<String> bfsTraversal(String startVertex) {
        return graph.bfs(startVertex);
    }

    // Get Recommendations
    public List<BookInfo> getRecommendations(String isbn) {

        List<BookInfo> recommendations = new ArrayList<>();

        BookInfo selectedBook = books.get(isbn);

        if (selectedBook == null) {
            return recommendations;
        }

        List<String> traversalOrder =
                bfsTraversal(selectedBook.getVertex());

        for (String vertex : traversalOrder) {

            if (vertex.startsWith("BOOK_")
                    && !vertex.equals(selectedBook.getVertex())) {

                String bookISBN = vertex.substring(5);

                BookInfo book = books.get(bookISBN);

                if (book != null) {
                    recommendations.add(book);
                }
            }
        }

        return recommendations;
    }

    // Display Adjacency List
    public void displayAdjacencyList() {
        graph.display();
    }

    // Display Recommendations
    public void displayRecommendations(String isbn) {

        BookInfo selectedBook = books.get(isbn);

        if (selectedBook == null) {
            System.out.println("Book ISBN not found.");
            return;
        }

        System.out.println("\nBOOK RECOMMENDATION RESULTS");
        System.out.println("Selected Book: "
                + selectedBook.title);
        System.out.println("ISBN: " + selectedBook.isbn);

        List<BookInfo> recommendations =
                getRecommendations(isbn);

        if (recommendations.isEmpty()) {
            System.out.println("No related books found.");
            return;
        }

        for (BookInfo book : recommendations) {

            System.out.println("\nISBN: " + book.isbn);
            System.out.println("Title: " + book.title);
            System.out.println("Author: " + book.author);
            System.out.println("Category: " + book.category);
        }
    }

    // Get traversal order by ISBN
    public List<String> getTraversalOrder(String isbn) {

        BookInfo book = books.get(isbn);

        if (book == null) {
            return Collections.emptyList();
        }

        return bfsTraversal(book.getVertex());
    }
}
