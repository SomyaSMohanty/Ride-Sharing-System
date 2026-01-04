/**
 * The Graph class provides a comprehensive representation of the road network as a graph
 * and allows for basic operations like adding nodes and edges, retrieving neighbors,
 * and getting travel times.
 */

import java.util.*;

public class Graph {
    private Map<String, Node> nodes;  // Maps node id to Node object
    private Map<Node, List<Edge>> adjacencyList;  // Maps node to list of outgoing edges

    // Constructor to initialize the graph
    public Graph() {
        nodes = new HashMap<>();
        adjacencyList = new HashMap<>();
    }

    // Method to add a node to the graph
    public void addNode(Node node) {
        nodes.put(node.getId(), node);
        adjacencyList.putIfAbsent(node, new ArrayList<>());
    }

    /**
     * Implement method to add an edge to the graph, creating a bidirectional connection.
     * 1. Add the edge to the adjacency list for the source node.
     * 2. Get the destination node from the edge.
     * 3. Create a second edge in the opposite direction to make the graph bidirectional.
     * 4. Add the reverse edge to the adjacency list for the destination node.
     */
    public void addEdge(Edge edge) {
        nodes.putIfAbsent(edge.getSource().getId(), edge.getSource());
        nodes.putIfAbsent(edge.getDestination().getId(), edge.getDestination());

        adjacencyList.putIfAbsent(edge.getSource(), new ArrayList<>());
        adjacencyList.get(edge.getSource()).add(edge);

        adjacencyList.putIfAbsent(edge.getDestination(), new ArrayList<>());
        Edge reverse = new Edge(edge.getDestination(), edge.getSource(), edge.getTravelTime());
        adjacencyList.get(edge.getDestination()).add(reverse);
    }

    // Method to get the neighbors of a node
    public List<Edge> getNeighbors(Node node) {
        return adjacencyList.get(node);
    }

    /**
     * Implement method to get the travel time between two nodes using Dijkstra's algorithm.
     * 1. Use Dijkstra's algorithm to find the shortest path from the source to the destination.
     * 2. Retrieve the total travel time from the shortest path.
     * 3. Return the travel time if a path exists, otherwise return a high value indicating no path was found.
     */
    public int getTravelTime(Node source, Node destination) {
        Path path = DijkstraAlgorithm.findShortestPath(this, source, destination);
        if (path == null || path.getNodes().isEmpty()) {
            return Integer.MAX_VALUE;
        }
        return path.getTotalTravelTime();
    }

    // Method to get a node by its id
    public Node getNode(String id) {
        return nodes.get(id);
    }

    // Method to get all nodes in the graph
    public Collection<Node> getNodes() {
        return nodes.values();
    }

    // Method to display the graph
    public void displayGraph() {
        for (Node node : adjacencyList.keySet()) {
            System.out.print(node + " -> ");
            List<Edge> edges = adjacencyList.get(node);
            for (Edge edge : edges) {
                System.out.print(edge.getDestination() + " (" + edge.getTravelTime() + " mins), ");
            }
            System.out.println();
        }
    }
}