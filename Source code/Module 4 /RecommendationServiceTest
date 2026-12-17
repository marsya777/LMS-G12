import java.util.*;

public class RecommendationServiceTest {

    private static int passed = 0;
    private static int failed = 0;

    private static RecommendationService createService() {
        RecommendationService service = new RecommendationService();

        service.addBook("500", "Java Basics", "Ali", "Programming");
        service.addBook("300", "Data Structures", "Siti", "Programming");
        service.addBook("700", "World History", "John", "History");
        service.addBook("200", "Algorithms", "Mei", "Programming");
        service.addBook("400", "Physics 101", "Raj", "Science");
        service.addBook("600", "Novel One", "Ana", "Fiction");
        service.addBook("800", "Novel Two", "Ben", "Fiction");

        return service;
    }

    private static void check(String testName, boolean condition,
                              String actualResult) {
        if (condition) {
            passed++;
            System.out.println(testName + " | " + actualResult + " | PASS");
        } else {
            failed++;
            System.out.println(testName + " | " + actualResult + " | FAIL");
        }
    }

    private static List<String> getIsbns(
            List<RecommendationService.BookInfo> books) {
        List<String> result = new ArrayList<>();
        for (RecommendationService.BookInfo book : books) {
            result.add(book.isbn);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("       RECOMMENDATION SERVICE - DS4 MODULE TEST");
        System.out.println("====================================================");

        // T1: Build graph using the seven supplied test books
        RecommendationService service = createService();
        List<String> expectedTraversal = Arrays.asList(
                "BOOK_500", "CATEGORY_Programming",
                "BOOK_300", "BOOK_200"
        );
        List<String> actualTraversal = service.getTraversalOrder("500");
        check("T1 Graph construction and traversal",
                expectedTraversal.equals(actualTraversal),
                "Traversal order = " + actualTraversal);

        // T2: Recommend books in the Programming category
        List<String> programmingBooks = getIsbns(
                service.getRecommendations("500"));
        check("T2 BFS recommendation - Programming",
                programmingBooks.equals(Arrays.asList("300", "200")),
                "Recommended ISBNs = " + programmingBooks);

        // T3: Recommend books in the Fiction category
        List<String> fictionBooks = getIsbns(
                service.getRecommendations("600"));
        check("T3 BFS recommendation - Fiction",
                fictionBooks.equals(Collections.singletonList("800")),
                "Recommended ISBNs = " + fictionBooks);

        // T4: History has no other book in the same category
        List<String> historyBooks = getIsbns(
                service.getRecommendations("700"));
        check("T4 BFS recommendation - History",
                historyBooks.isEmpty(),
                "Recommended ISBNs = " + historyBooks);

        // T5: Starting ISBN does not exist
        List<String> invalidBooks = getIsbns(
                service.getRecommendations("999"));
        check("T5 Invalid starting ISBN",
                invalidBooks.isEmpty(),
                "Recommended ISBNs = " + invalidBooks);

        // T6: Empty graph returns no recommendation
        RecommendationService emptyService = new RecommendationService();
        boolean emptyGraphWorks =
                emptyService.getRecommendations("500").isEmpty()
                && emptyService.getTraversalOrder("500").isEmpty();
        check("T6 Empty graph",
                emptyGraphWorks,
                "No traversal or recommendations returned");

        // T7: Adding the same edge again does not duplicate traversal nodes
        List<String> beforeDuplicate = service.getTraversalOrder("500");
        service.addEdge("BOOK_500", "CATEGORY_Programming");
        List<String> afterDuplicate = service.getTraversalOrder("500");
        check("T7 Duplicate edge",
                beforeDuplicate.equals(afterDuplicate),
                "Traversal unchanged = " + afterDuplicate);

        // T8: Selected starting book is excluded from recommendations
        boolean startBookExcluded = !programmingBooks.contains("500");
        check("T8 Exclude selected starting book",
                startBookExcluded,
                "Starting ISBN 500 excluded from " + programmingBooks);

        System.out.println("----------------------------------------------------");
        System.out.println("TOTAL PASSED: " + passed);
        System.out.println("TOTAL FAILED: " + failed);
        System.out.println("====================================================");
        System.out.println(failed == 0
                ? "ALL RECOMMENDATION SERVICE TESTS PASSED"
                : "SOME RECOMMENDATION SERVICE TESTS FAILED");
        System.out.println("====================================================");
    }
}
