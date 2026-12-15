import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Result returned after trying to dispatch an ambulance. */
public class DispatchResult {
    private final boolean successful;
    private final String message;
    private final String ambulanceId;
    private final String incidentLocation;
    private final int totalCost;
    private final List<String> route;

    private DispatchResult(boolean successful, String message, String ambulanceId,
                           String incidentLocation, int totalCost, List<String> route) {
        this.successful = successful;
        this.message = message;
        this.ambulanceId = ambulanceId;
        this.incidentLocation = incidentLocation;
        this.totalCost = totalCost;
        this.route = new ArrayList<>(route);
    }

    public static DispatchResult success(Ambulance ambulance, String incident, PathResult path) {
        return new DispatchResult(true, "Ambulance assigned.", ambulance.getId(),
                incident, path.getDistance(), path.getPath());
    }

    public static DispatchResult failure(String message) {
        return new DispatchResult(false, message, null, null,
                Integer.MAX_VALUE, Collections.emptyList());
    }

    public boolean isSuccessful() { return successful; }
    public String getMessage() { return message; }
    public String getAmbulanceId() { return ambulanceId; }
    public String getIncidentLocation() { return incidentLocation; }
    public int getTotalCost() { return totalCost; }
    public List<String> getRoute() { return Collections.unmodifiableList(route); }
}
