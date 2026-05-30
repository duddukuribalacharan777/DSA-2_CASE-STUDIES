public class Main {

    public static void main(String[] args) {

        Graph graph = new Graph();

        // Add Railway Connections

        graph.addEdge("SBC", "MAS");
        graph.addEdge("SBC", "HYD");

        graph.addEdge("MAS", "HWH");
        graph.addEdge("MAS", "CSTM");

        graph.addEdge("CSTM", "HYD");
        graph.addEdge("CSTM", "NDLS");

        graph.addEdge("NDLS", "HWH");
        graph.addEdge("NDLS", "BPL");

        graph.addEdge("HWH", "PNBE");

        graph.addEdge("BPL", "PNBE");

        graph.addEdge("HYD", "NDLS");

        System.out.println("IRCTC Railway Network");

        System.out.println("\nFinding shortest route from SBC to PNBE");

        // BFS Shortest Path
        graph.bfsShortestPath("SBC", "PNBE");
    }
}