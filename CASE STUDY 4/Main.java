public class Main {

    public static void main(String[] args) {

        Graph graph = new Graph();

        // Road Connections

        graph.addEdge("KOR", "MGR", 4);

        graph.addEdge("KOR", "HSR", 8);

        graph.addEdge("MGR", "EC", 8);

        graph.addEdge("HSR", "EC", 10);

        graph.addEdge("MGR", "BTM", 5);

        graph.addEdge("BTM", "EC", 4);

        System.out.println(
                "Google Maps Route Recompute\n");

        System.out.println(
                "Finding shortest route from KOR to EC");

        // Run Dijkstra
        graph.dijkstra("KOR", "EC");
    }
}