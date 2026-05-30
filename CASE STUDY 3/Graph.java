import java.util.*;

class Graph {

    private HashMap<String, ArrayList<String>> adjList;

    Graph() {

        adjList = new HashMap<>();
    }

    // Add Edge
    void addEdge(String source, String destination) {

        adjList.putIfAbsent(source, new ArrayList<>());
        adjList.putIfAbsent(destination, new ArrayList<>());

        adjList.get(source).add(destination);
        adjList.get(destination).add(source);
    }

    // BFS Shortest Path
    void bfsShortestPath(String start, String end) {

        Queue<String> queue = new LinkedList<>();

        HashMap<String, Boolean> visited = new HashMap<>();

        HashMap<String, String> parent = new HashMap<>();

        // Initialize
        for (String station : adjList.keySet()) {

            visited.put(station, false);
        }

        queue.add(start);
        visited.put(start, true);

        // BFS
        while (!queue.isEmpty()) {

            String current = queue.poll();

            for (String neighbor : adjList.get(current)) {

                if (!visited.get(neighbor)) {

                    visited.put(neighbor, true);

                    parent.put(neighbor, current);

                    queue.add(neighbor);
                }
            }
        }

        // Reconstruct Path
        ArrayList<String> path = new ArrayList<>();

        String current = end;

        while (current != null) {

            path.add(current);
            current = parent.get(current);
        }

        Collections.reverse(path);

        // Output
        System.out.println("\nShortest Path:");

        for (String station : path) {

            System.out.print(station + " ");
        }

        System.out.println();

        System.out.println("\nMinimum Hops: "
                + (path.size() - 1));
    }
}