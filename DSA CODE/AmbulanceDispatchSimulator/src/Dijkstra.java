import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/** Finds minimum-cost routes when all road weights are non-negative. */
public class Dijkstra {
    public static PathResult findShortestPath(Graph graph, String source, String destination) {
        if (!graph.hasLocation(source) || !graph.hasLocation(destination)) {
            return new PathResult(Integer.MAX_VALUE, Collections.emptyList());
        }

        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        PriorityQueue<NodeDistance> queue = new PriorityQueue<>();

        distances.put(source, 0);
        queue.offer(new NodeDistance(source, 0));

        while (!queue.isEmpty()) {
            NodeDistance current = queue.poll();

            // Ignore an old queue entry if a better distance was already found.
            if (current.distance != distances.getOrDefault(current.location, Integer.MAX_VALUE)) {
                continue;
            }

            if (current.location.equals(destination)) {
                break;
            }

            for (Edge road : graph.getNeighbours(current.location)) {
                int newDistance = current.distance + road.getDistance();
                int oldDistance = distances.getOrDefault(road.getDestination(), Integer.MAX_VALUE);

                if (newDistance < oldDistance) {
                    distances.put(road.getDestination(), newDistance);
                    previous.put(road.getDestination(), current.location);
                    queue.offer(new NodeDistance(road.getDestination(), newDistance));
                }
            }
        }

        int finalDistance = distances.getOrDefault(destination, Integer.MAX_VALUE);
        if (finalDistance == Integer.MAX_VALUE) {
            return new PathResult(Integer.MAX_VALUE, Collections.emptyList());
        }

        List<String> path = new ArrayList<>();
        String step = destination;
        while (step != null) {
            path.add(step);
            if (step.equals(source)) {
                break;
            }
            step = previous.get(step);
        }
        Collections.reverse(path);

        if (path.isEmpty() || !path.get(0).equals(source)) {
            return new PathResult(Integer.MAX_VALUE, Collections.emptyList());
        }
        return new PathResult(finalDistance, path);
    }

    private static class NodeDistance implements Comparable<NodeDistance> {
        private final String location;
        private final int distance;

        private NodeDistance(String location, int distance) {
            this.location = location;
            this.distance = distance;
        }

        @Override
        public int compareTo(NodeDistance other) {
            return Integer.compare(this.distance, other.distance);
        }
    }
}
