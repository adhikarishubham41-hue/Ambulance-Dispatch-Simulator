# Ambulance Dispatch Simulator

A simple Java console project based on the supplied synopsis: **Graph-Based Route Optimization & Automated Emergency Dispatch Using Dijkstra’s Algorithm and Priority Queues in Java**.

## Features

- Models locations as graph vertices and roads as non-negative weighted edges.
- Stores the road network using an adjacency list.
- Uses Dijkstra's shortest-path algorithm and Java `PriorityQueue`.
- Compares all available ambulances and selects the one with the lowest reachable route cost.
- Displays the ambulance ID, complete route, and total route cost.
- Marks the assigned ambulance Busy. Completing the simulated trip moves it to the incident location and makes it Available again.
- Keeps a simple dispatch history.

## Requirements

- JDK 17 or later
- IntelliJ IDEA, Eclipse, or Visual Studio Code

## Run from a terminal

Open a terminal in the project folder and run:

```bash
javac -d out src/*.java
java -cp out Main
```

On Windows PowerShell, the same commands work when JDK is installed and `javac` is on PATH.

## Run in an IDE

1. Open the `AmbulanceDispatchSimulator` folder.
2. Mark `src` as the source folder if your IDE asks.
3. Run `Main.java`.

## Menu

1. View city road network
2. View ambulance status
3. Receive emergency and dispatch ambulance
4. Complete an ambulance trip
5. View dispatch history
0. Exit

## Sample data

The project starts with a small fictional road network and three ambulances:

- `AMB-101` at Central Hospital
- `AMB-102` at University
- `AMB-103` at Airport Road

Road costs are fixed sample distances in kilometres. They are used only for demonstrating the algorithm.

## Main classes

| Class | Responsibility |
|---|---|
| `Main` | Console menu and user input |
| `Graph` | Road network using an adjacency list |
| `Edge` | One weighted road |
| `Dijkstra` | Shortest path using a min-priority queue |
| `PathResult` | Shortest distance and route |
| `Ambulance` | Ambulance ID, location, and availability |
| `Dispatcher` | Selects and assigns the best ambulance |
| `DispatchResult` | Stores a dispatch outcome |
| `SampleCity` | Creates sample roads and ambulances |

## Complexity

For an adjacency-list graph with `V` vertices and `E` edges, Dijkstra's algorithm with a binary-heap priority queue has time complexity `O((V + E) log V)`. The graph uses `O(V + E)` space.

## Scope and limitations

This is an educational simulator, not a real emergency dispatch service. It uses fixed road weights and sample locations. It does not include live GPS, live traffic, verified road closures, external map APIs, or real ambulance integrations. A graphical map, database storage, and multi-incident dashboard are future enhancements listed in the synopsis.
