package lms.recommendation;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/** Undirected graph stored as an adjacency list, with Breadth-First Search. */
public class BookGraph {

    private final Map<String, List<String>> adjacencyList = new LinkedHashMap<>();

    public void addVertex(String vertex) {
        adjacencyList.putIfAbsent(vertex, new ArrayList<>());
    }

    public void addEdge(String from, String to) {
        addVertex(from);
        addVertex(to);
        if (!adjacencyList.get(from).contains(to)) {
            adjacencyList.get(from).add(to);
        }
        if (!adjacencyList.get(to).contains(from)) {
            adjacencyList.get(to).add(from);
        }
    }

    public void removeVertex(String vertex) {
        List<String> neighbors = adjacencyList.remove(vertex);
        if (neighbors == null) {
            return;
        }
        for (String neighbor : neighbors) {
            adjacencyList.get(neighbor).remove(vertex);
        }
    }

    public List<String> bfs(String startVertex) {
        List<String> traversalOrder = new ArrayList<>();
        if (!adjacencyList.containsKey(startVertex)) {
            return traversalOrder;
        }
        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new LinkedHashSet<>();
        queue.offer(startVertex);
        visited.add(startVertex);
        while (!queue.isEmpty()) {
            String current = queue.poll();
            traversalOrder.add(current);
            for (String neighbor : adjacencyList.get(current)) {
                if (visited.add(neighbor)) {
                    queue.offer(neighbor);
                }
            }
        }
        return traversalOrder;
    }

    public void display() {
        System.out.println("\nGRAPH ADJACENCY LIST");
        for (Map.Entry<String, List<String>> entry : adjacencyList.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
