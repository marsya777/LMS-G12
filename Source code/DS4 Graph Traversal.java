import java.util.*;

public class GraphTraversalMain {
    static class Book {
        String isbn, title, author, category;
        Book(String isbn, String title, String author, String category) {
            this.isbn = isbn;
            this.title = title;
            this.author = author;
            this.category = category;
        }
        String vertex() { return "BOOK_" + isbn; }
    }

    static class Graph {
        private final Map<String, List<String>> adjacencyList = new LinkedHashMap<>();
        private final Map<String, Book> books = new LinkedHashMap<>();

        void addVertex(String vertex) {
            adjacencyList.putIfAbsent(vertex, new ArrayList<>());
        }

        void addEdge(String from, String to) {
            addVertex(from);
            addVertex(to);
            if (!adjacencyList.get(from).contains(to)) adjacencyList.get(from).add(to);
            if (!adjacencyList.get(to).contains(from)) adjacencyList.get(to).add(from);
        }

        void addBook(Book book) {
            books.put(book.isbn, book);
            addEdge(book.vertex(), "CATEGORY_" + book.category);
        }

        List<String> bfsOrder(String startVertex) {
            List<String> order = new ArrayList<>();
            if (!adjacencyList.containsKey(startVertex)) return order;
            Queue<String> queue = new ArrayDeque<>();
            Set<String> visited = new LinkedHashSet<>();
            queue.offer(startVertex);
            visited.add(startVertex);
            while (!queue.isEmpty()) {
                String current = queue.poll();
                order.add(current);
                for (String neighbor : adjacencyList.get(current)) {
                    if (visited.add(neighbor)) queue.offer(neighbor);
                }
            }
            return order;
        }

        List<Book> recommendations(String startIsbn) {
            Book start = books.get(startIsbn);
            List<Book> result = new ArrayList<>();
            if (start == null) return result;
            List<String> order = bfsOrder(start.vertex());
            for (String vertex : order) {
                if (vertex.startsWith("BOOK_") && !vertex.equals(start.vertex())) {
                    Book book = books.get(vertex.substring("BOOK_".length()));
                    if (book != null) result.add(book);
                }
            }
            return result;
        }

        void displayAdjacencyList() {
            for (Map.Entry<String, List<String>> entry : adjacencyList.entrySet()) {
                System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
            }
        }
        int vertexCount() { return adjacencyList.size(); }
        int edgeCount() {
            int sum = 0;
            for (List<String> neighbours : adjacencyList.values()) sum += neighbours.size();
            return sum / 2;
        }
    }

    public static void main(String[] args) {
        Graph graph = new Graph();
        graph.addBook(new Book("500", "Java Basics", "Ali", "Programming"));
        graph.addBook(new Book("300", "Data Structures", "Siti", "Programming"));
        graph.addBook(new Book("700", "World History", "John", "History"));
        graph.addBook(new Book("200", "Algorithms", "Mei", "Programming"));
        graph.addBook(new Book("400", "Physics 101", "Raj", "Science"));
        graph.addBook(new Book("600", "Novel One", "Ana", "Fiction"));
        graph.addBook(new Book("800", "Novel Two", "Ben", "Fiction"));

        System.out.println("============================================================");
        System.out.println("             LIBRARY MANAGEMENT SYSTEM");
        System.out.println("              GRAPH TRAVERSAL MAIN TEST");
        System.out.println("============================================================");
        System.out.println("\n[1] GRAPH CONSTRUCTION");
        System.out.println("Graph created successfully.");
        System.out.println("Total vertices: " + graph.vertexCount());
        System.out.println("Total edges: " + graph.edgeCount());
        
        System.out.println("\n[2] ADJACENCY LIST");
        graph.displayAdjacencyList();

        String selectedIsbn = "500";
        Book selected = graph.books.get(selectedIsbn);
        System.out.println("\n[3] BOOK SELECTED");
        System.out.println("ISBN: " + selected.isbn);
        System.out.println("Title: " + selected.title);
        System.out.println("Category: " + selected.category);

        System.out.println("\n[4] BFS TRAVERSAL ORDER");
        for (String vertex : graph.bfsOrder(selected.vertex())) {
            if (vertex.startsWith("BOOK_")) {
                Book b = graph.books.get(vertex.substring(5));
                System.out.println("  " + b.title + " (" + b.isbn + ")");
            } else {
                System.out.println("  " + vertex.substring("CATEGORY_".length()) + " [Category]");
            }
        }

        System.out.println("\n[5] RECOMMENDED BOOKS");
        List<Book> recommendations = graph.recommendations(selectedIsbn);
        if (recommendations.isEmpty()) {
            System.out.println("No related books found.");
        } else {
            for (Book book : recommendations) {
                System.out.println("  ISBN: " + book.isbn + " | Title: " + book.title
                        + " | Author: " + book.author + " | Category: " + book.category);
            }
        }
        System.out.println("\n============================================================");
        System.out.println("MAIN TEST COMPLETED");
        System.out.println("============================================================");
    }
}

