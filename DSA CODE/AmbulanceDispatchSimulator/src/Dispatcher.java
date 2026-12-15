import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Compares all available ambulances and assigns the one with the lowest route cost. */
public class Dispatcher {
    private final Graph graph;
    private final List<Ambulance> ambulances;
    private final List<String> dispatchHistory = new ArrayList<>();

    public Dispatcher(Graph graph, List<Ambulance> ambulances) {
        this.graph = graph;
        this.ambulances = ambulances;
    }

    public DispatchResult dispatch(String incidentLocation) {
        if (!graph.hasLocation(incidentLocation)) {
            return DispatchResult.failure("Unknown incident location.");
        }

        Ambulance bestAmbulance = null;
        PathResult bestPath = null;

        for (Ambulance ambulance : ambulances) {
            if (!ambulance.isAvailable()) {
                continue;
            }

            PathResult candidate = Dijkstra.findShortestPath(
                    graph, ambulance.getCurrentLocation(), incidentLocation);

            if (candidate.isReachable()
                    && (bestPath == null || candidate.getDistance() < bestPath.getDistance())) {
                bestAmbulance = ambulance;
                bestPath = candidate;
            }
        }

        if (bestAmbulance == null) {
            return DispatchResult.failure(
                    "No available and reachable ambulance for this incident.");
        }

        bestAmbulance.assignTo(incidentLocation);
        dispatchHistory.add(bestAmbulance.getId() + " dispatched to " + incidentLocation
                + " | Route: " + String.join(" -> ", bestPath.getPath())
                + " | Cost: " + bestPath.getDistance() + " km");
        return DispatchResult.success(bestAmbulance, incidentLocation, bestPath);
    }

    public String completeTrip(String ambulanceId) {
        for (Ambulance ambulance : ambulances) {
            if (ambulance.getId().equalsIgnoreCase(ambulanceId)) {
                if (ambulance.isAvailable()) {
                    return "That ambulance is already Available.";
                }
                ambulance.completeTrip();
                return ambulance.getId() + " has reached "
                        + ambulance.getCurrentLocation()
                        + " and is now Available.";
            }
        }
        return "Ambulance ID not found.";
    }

    public void displayAmbulances() {
        System.out.println("\n----------- AMBULANCE STATUS -----------");
        for (Ambulance ambulance : ambulances) {
            System.out.printf("%-8s | Location: %-18s | Status: %s",
                    ambulance.getId(), ambulance.getCurrentLocation(),
                    ambulance.isAvailable() ? "Available" : "Busy");
            if (!ambulance.isAvailable()) {
                System.out.print(" | Incident: " + ambulance.getAssignedIncident());
            }
            System.out.println();
        }
        System.out.println("----------------------------------------");
    }

    public void displayBusyAmbulances() {
        System.out.println("\nBusy ambulances:");
        boolean found = false;
        for (Ambulance ambulance : ambulances) {
            if (!ambulance.isAvailable()) {
                System.out.println("- " + ambulance.getId()
                        + " (incident: " + ambulance.getAssignedIncident() + ")");
                found = true;
            }
        }
        if (!found) {
            System.out.println("There are no busy ambulances.");
        }
    }

    public void displayDispatchHistory() {
        System.out.println("\n----------- DISPATCH HISTORY -----------");
        if (dispatchHistory.isEmpty()) {
            System.out.println("No emergency has been dispatched yet.");
        } else {
            for (int i = 0; i < dispatchHistory.size(); i++) {
                System.out.println((i + 1) + ". " + dispatchHistory.get(i));
            }
        }
        System.out.println("----------------------------------------");
    }
}
