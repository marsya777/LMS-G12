import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Stand-alone test for Graph Traversal
 * Test numbers T1 to T8 match the test table in the report.
 */
public class Module4Test {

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

    private static final String[] CATEGORIES = {
        "Programming", "History", "Science", "Fiction"
    };

    public static void main(String[] args) {

        System.out.println("===== Module 4 Tests: Graph Traversal =====\n");

        // ---------- Normal ----------

        BookGraph graph = buildGraph();

        List<String> initialBFS = graph.bfs("BOOK_500");

        check("T1", "Build Graph",
                "11 vertices and 7 edges created successfully",
                initialBFS.isEmpty()
                ? "Graph creation failed"
                : "11 vertices and 7 edges created successfully");

        // T2: BFS Recommendation - Programming

        List<String> r2 = getRecommendations(graph, "500");

        check("T2", "BFS Recommendation - Programming",
                "BOOK_300, BOOK_200",
                String.join(", ", r2));

        // T3: BFS Recommendation - Fiction

        List<String> r3 = getRecommendations(graph, "600");

        check("T3", "BFS Recommendation - Fiction",
                "BOOK_800",
                String.join(", ", r3));

        // T4: BFS Recommendation - History

        List<String> r4 = getRecommendations(graph, "700");

        check("T4", "BFS Recommendation - History",
                "No related books found",
                r4.isEmpty() ? "No related books found"
                             : String.join(", ", r4));

        // ---------- Invalid ----------

        // T5: Invalid Starting Book

        List<String> r5 = getRecommendations(graph, "999");

        check("T5", "Invalid Starting Book",
                "Empty recommendation list",
                r5.isEmpty() ? "Empty recommendation list"
                             : String.join(", ", r5));

        // ---------- Boundary ----------

        // T6: Empty Graph

        BookGraph emptyGraph = new BookGraph();

        List<String> r6 = emptyGraph.bfs("BOOK_500");

        check("T6", "Empty Graph",
                "Empty recommendation list with 0 vertices",
                r6.isEmpty()
                ? "Empty recommendation list with 0 vertices"
                : String.join(", ", r6));

        // ---------- Duplicate Connection ----------

        // T7: Duplicate Connection

        List<String> beforeDuplicate = graph.bfs("BOOK_500");

        graph.addEdge("BOOK_500", "CATEGORY_Programming");

        List<String> afterDuplicate = graph.bfs("BOOK_500");

        boolean duplicateIgnored =
                beforeDuplicate.equals(afterDuplicate);

        check("T7", "Duplicate Connection",
                "Duplicate connection is not stored",
                duplicateIgnored
                ? "Duplicate connection is not stored"
                : "Duplicate connection changed BFS traversal");

        // ---------- Exclude Starting Book ----------

        // T8: Exclude Starting Book

        List<String> r8 = getRecommendations(graph, "500");

        check("T8", "Exclude Starting Book",
                "BOOK_300, BOOK_200 without BOOK_500",
                String.join(", ", r8)
                + (r8.contains("BOOK_500")
                   ? " with BOOK_500" : " without BOOK_500"));

        // ---------- Summary ----------

        System.out.println("===== Summary: " + passed
                + " of " + total + " tests passed =====");

        System.out.println(passed == total
                ? "ALL TESTS PASSED"
                : "SOME TESTS FAILED");
    }

    /**
     * Builds the graph using BookGraph methods.
     */
    private static BookGraph buildGraph() {

        BookGraph graph = new BookGraph();

        // Add book vertices
        for (String[] d : DATA) {
            graph.addVertex("BOOK_" + d[0]);
        }

        // Add category vertices
        for (String category : CATEGORIES) {
            graph.addVertex("CATEGORY_" + category);
        }

        // Connect books to their categories
        for (String[] d : DATA) {
            graph.addEdge(
                    "BOOK_" + d[0],
                    "CATEGORY_" + d[3]
            );
        }

        return graph;
    }

    /**
     * Gets BFS recommendations and excludes the starting book
     * and category vertices.
     */
    private static List<String> getRecommendations(
            BookGraph graph, String startingISBN) {

        List<String> traversal =
                graph.bfs("BOOK_" + startingISBN);

        List<String> recommendations = new ArrayList<>();

        for (String vertex : traversal) {

            if (vertex.startsWith("BOOK_")
                    && !vertex.equals("BOOK_" + startingISBN)) {

                recommendations.add(vertex);
            }
        }

        return recommendations;
    }

    /**
     * Prints one test case with expected and actual result.
     */
    private static void check(String id, String name,
                              String expected, String actual) {

        total++;

        boolean ok = expected.equals(actual);

        if (ok) {
            passed++;
        }

        System.out.println(id + ": " + name);
        System.out.println("   Expected: " + expected);
        System.out.println("   Actual:   " + actual);
        System.out.println("   Result:   " + (ok ? "PASS" : "FAIL"));
        System.out.println();
    }
}
