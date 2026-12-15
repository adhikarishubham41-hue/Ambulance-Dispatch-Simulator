/** Represents one ambulance and its current simulation status. */
public class Ambulance {
    private final String id;
    private String currentLocation;
    private boolean available;
    private String assignedIncident;

    public Ambulance(String id, String currentLocation) {
        this.id = id;
        this.currentLocation = currentLocation;
        this.available = true;
        this.assignedIncident = null;
    }

    public String getId() {
        return id;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getAssignedIncident() {
        return assignedIncident;
    }

    public void assignTo(String incident) {
        available = false;
        assignedIncident = incident;
    }

    public void completeTrip() {
        if (assignedIncident != null) {
            currentLocation = assignedIncident;
        }
        assignedIncident = null;
        available = true;
    }
}
