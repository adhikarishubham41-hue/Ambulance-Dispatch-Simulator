import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Stores the shortest distance and route found by Dijkstra's algorithm. */
public class PathResult {
    private final int distance;
    private final List<String> path;

    public PathResult(int distance, List<String> path) {
        this.distance = distance;
        this.path = new ArrayList<>(path);
    }

    public int getDistance() {
        return distance;
    }

    public List<String> getPath() {
        return Collections.unmodifiableList(path);
    }

    public boolean isReachable() {
        return distance != Integer.MAX_VALUE;
    }
}
