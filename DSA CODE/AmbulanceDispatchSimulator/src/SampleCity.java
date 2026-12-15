import java.util.ArrayList;
import java.util.List;

/** Creates a small sample road network and ambulance fleet for demonstration. */
public class SampleCity {
    public static Graph createRoadNetwork() {
        Graph graph = new Graph();

        graph.addRoad("Central Hospital", "City Center", 4);
        graph.addRoad("Central Hospital", "North Junction", 6);
        graph.addRoad("City Center", "Market Square", 3);
        graph.addRoad("City Center", "East Junction", 5);
        graph.addRoad("North Junction", "Market Square", 2);
        graph.addRoad("North Junction", "University", 7);
        graph.addRoad("Market Square", "East Junction", 2);
        graph.addRoad("Market Square", "Railway Station", 6);
        graph.addRoad("East Junction", "Airport Road", 4);
        graph.addRoad("East Junction", "Railway Station", 3);
        graph.addRoad("University", "Railway Station", 5);
        graph.addRoad("Airport Road", "Railway Station", 4);

        return graph;
    }

    public static List<Ambulance> createAmbulances() {
        List<Ambulance> ambulances = new ArrayList<>();
        ambulances.add(new Ambulance("AMB-101", "Central Hospital"));
        ambulances.add(new Ambulance("AMB-102", "University"));
        ambulances.add(new Ambulance("AMB-103", "Airport Road"));
        return ambulances;
    }
}
