import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A weighted, undirected graph represented with an adjacency list.
 * Each vertex is a location and each edge is a road with a non-negative cost.
 */
public class Graph {
    private final Map<String, List<Edge>> adjacencyList = new HashMap<>();

    public void addLocation(String location) {
        adjacencyList.putIfAbsent(location, new ArrayList<>());
    }

    public void addRoad(String from, String to, int distance) {
        if (distance < 0) {
            throw new IllegalArgumentException("Road cost cannot be negative.");
        }
        addLocation(from);
        addLocation(to);
        adjacencyList.get(from).add(new Edge(to, distance));
        adjacencyList.get(to).add(new Edge(from, distance));
    }

    public List<Edge> getNeighbours(String location) {
        return adjacencyList.getOrDefault(location, Collections.emptyList());
    }

    public boolean hasLocation(String location) {
        return adjacencyList.containsKey(location);
    }

    public void displayLocations() {
        for (String location : adjacencyList.keySet()) {
            System.out.println("- " + location);
        }
    }

    public void displayRoadNetwork() {
        System.out.println("\n----------- CITY ROAD NETWORK -----------");
        for (String location : adjacencyList.keySet()) {
            System.out.print(location + " : ");
            List<Edge> roads = adjacencyList.get(location);
            for (int i = 0; i < roads.size(); i++) {
                Edge edge = roads.get(i);
                System.out.print(edge.getDestination() + " (" + edge.getDistance() + " km)");
                if (i < roads.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
        System.out.println("-----------------------------------------");
    }
}
