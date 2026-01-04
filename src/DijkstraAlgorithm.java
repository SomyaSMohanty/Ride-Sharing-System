/**
 * The DijkstraAlgorithm class implements Dijkstra's algorithm for finding the shortest path between
 * two nodes in a graph. Utilizing a priority queue and dynamic programming techniques, it efficiently
 * explores the graph's nodes, updating the shortest distances from the source node and previous nodes
 * in the shortest path. This class encapsulates the functionality required to compute optimal routes
 * within a transportation network, facilitating efficient navigation and resource allocation in
 * various applications such as ride-sharing systems and route planning tools.
 */
import java.util.*;

public class DijkstraAlgorithm {
    /**
     * Implement method to find the shortest path between two nodes in a graph.
     * 1. Initialise the distance of each node from the source node to int max.
     * 2. Set all previous nodes to null.
     * 3. Set the distance for the source node to 0.
     * 4. Add the source node to the min-heap with distance 0.
     * 5. While the min-heap is not empty:
     *    a. Poll the node with the smallest distance from the min-heap.
     *    b. If this node is the destination node, break the loop.
     *    c. Mark the current node as visited.
     *    d. For each neighbouring node of the current node:
     *       i. Skip the neighbour if it has already been visited.
     *       ii. Calculate the new tentative distance to the neighbour.
     *       iii. If the new distance is smaller than the currently known distance:
     *            - Update the distance to the neighbour.
     *            - Update the previous node for the neighbour.
     *            - Add the neighbour to the min-heap with the new distance.
     * 6. Initialise an empty path.
     * 7. Start from the destination node and backtrack using the previousNodes map:
     *    a. Add each node to the path.
     *    b. Move to the previous node.
     * 8. Reverse the path to get the correct order from source to destination.
     * 9. Set the total travel time for the path.
     * 10. Return the constructed path.
     */
    public static Path findShortestPath(Graph graph, Node source, Node destination) {
        Map<Node, Integer> distances = new HashMap<>();  // Map to store the shortest distances from the source node
        Map<Node, Node> previousNodes = new HashMap<>();  // Map to store the previous node in the shortest path

        PriorityQueue<Node> minHeap = new PriorityQueue<>(Comparator.comparingInt(distances::get));  // Priority queue to select the node with minimum distance
        Set<Node> visited = new HashSet<>();  // Set to keep track of visited nodes

        for (Node node : graph.getNodes()) {
            distances.put(node, Integer.MAX_VALUE);
            previousNodes.put(node, null);
        }

        distances.put(source, 0);
        minHeap.add(source);

        while (!minHeap.isEmpty()) {
            Node current = minHeap.poll();
            if (current == null) break;
            if (visited.contains(current)) continue;
            if (current.equals(destination)) break;
            visited.add(current);
            List<Edge> neighbors = graph.getNeighbors(current);
            if (neighbors == null) continue;
            for (Edge edge : neighbors) {
                Node neighbor = edge.getDestination();
                if (visited.contains(neighbor)) continue;
                int newDist = distances.get(current) + edge.getTravelTime();
                if (newDist < distances.getOrDefault(neighbor, Integer.MAX_VALUE)) {
                    distances.put(neighbor, newDist);
                    previousNodes.put(neighbor, current);
                    minHeap.add(neighbor);
                }
            }
        }

        Path path = new Path();
        Integer destDist = distances.get(destination);
        if (destDist == null || destDist == Integer.MAX_VALUE) {
            return path;
        }

        Node step = destination;
        while (step != null) {
            path.addNode(step);
            step = previousNodes.get(step);
        }

        Collections.reverse(path.getNodes());
        path.setTotalTravelTime(destDist);
        return path;
    }
}