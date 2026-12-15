import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Graph city = SampleCity.createRoadNetwork();
        List<Ambulance> ambulances = SampleCity.createAmbulances();
        Dispatcher dispatcher = new Dispatcher(city, ambulances);

        System.out.println("==============================================");
        System.out.println("        AMBULANCE DISPATCH SIMULATOR");
        System.out.println("  Graph-Based Route Optimization (Dijkstra)");
        System.out.println("==============================================");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    city.displayRoadNetwork();
                    break;
                case 2:
                    dispatcher.displayAmbulances();
                    break;
                case 3:
                    dispatchEmergency(dispatcher, city);
                    break;
                case 4:
                    completeTrip(dispatcher);
                    break;
                case 5:
                    dispatcher.displayDispatchHistory();
                    break;
                case 0:
                    running = false;
                    System.out.println("Exiting Ambulance Dispatch Simulator.");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a listed option.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n--------------- MAIN MENU ----------------");
        System.out.println("1. View city road network");
        System.out.println("2. View ambulance status");
        System.out.println("3. Receive emergency and dispatch ambulance");
        System.out.println("4. Complete an ambulance trip");
        System.out.println("5. View dispatch history");
        System.out.println("0. Exit");
        System.out.println("------------------------------------------");
    }

    private static void dispatchEmergency(Dispatcher dispatcher, Graph city) {
        System.out.println("\nAvailable locations:");
        city.displayLocations();
        String incident = readText("Enter incident location: ");
        if (!city.hasLocation(incident)) {
            System.out.println("Location not found. Please use a location shown above.");
            return;
        }

        DispatchResult result = dispatcher.dispatch(incident);
        if (!result.isSuccessful()) {
            System.out.println("ALERT: " + result.getMessage());
            return;
        }

        System.out.println("\n============= DISPATCH RESULT =============");
        System.out.println("Incident location : " + result.getIncidentLocation());
        System.out.println("Assigned ambulance: " + result.getAmbulanceId());
        System.out.println("Route             : " + String.join(" -> ", result.getRoute()));
        System.out.println("Total route cost  : " + result.getTotalCost() + " km");
        System.out.println("Ambulance status  : Busy");
        System.out.println("===========================================");
    }

    private static void completeTrip(Dispatcher dispatcher) {
        dispatcher.displayBusyAmbulances();
        String id = readText("Enter ambulance ID to complete its trip: ");
        String message = dispatcher.completeTrip(id);
        System.out.println(message);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
