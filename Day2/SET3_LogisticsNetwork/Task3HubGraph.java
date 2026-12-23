
package com.logistics;

import java.util.*;

public class Task3HubGraph {

    Map<Integer, List<Integer>> graph = new LinkedHashMap<>();

    void addHub(int hub) {
        graph.putIfAbsent(hub, new ArrayList<>());
    }

    void addRoute(int source, int destination) {

        addHub(source);
        addHub(destination);

        graph.get(source).add(destination);
        graph.get(destination).add(source);
    }

    void displayGraph() {

        System.out.println("===== LOGISTICS ADJACENCY LIST =====");

        for (int hub : graph.keySet()) {
            System.out.println(
                    hub + " -> " + graph.get(hub)
            );
        }
    }

    void shortestRouteBFS(int source, int destination) {

        System.out.println("\n===== SHORTEST ROUTE USING BFS =====");

        if (!graph.containsKey(source)
                || !graph.containsKey(destination)) {

            System.out.println("Invalid hub code.");
            return;
        }

        Queue<Integer> queue = new LinkedList<>();

        Set<Integer> visited = new HashSet<>();

        Map<Integer, Integer> parent = new HashMap<>();

        queue.add(source);
        visited.add(source);

        boolean found = false;

        while (!queue.isEmpty()) {

            int current = queue.poll();

            if (current == destination) {
                found = true;
                break;
            }

            for (int neighbour : graph.get(current)) {

                if (!visited.contains(neighbour)) {

                    visited.add(neighbour);
                    parent.put(neighbour, current);
                    queue.add(neighbour);
                }
            }
        }

        if (!found) {
            System.out.println("No route available.");
            return;
        }

        List<Integer> route = new ArrayList<>();

        int current = destination;

        while (current != source) {

            route.add(current);
            current = parent.get(current);
        }

        route.add(source);

        Collections.reverse(route);

        System.out.println("Shortest route: " + route);

        System.out.println(
                "Minimum number of hops: " + (route.size() - 1)
        );
    }

    void reachableHubsDFS(int start) {

        System.out.println("\n===== REACHABLE HUBS USING DFS =====");

        if (!graph.containsKey(start)) {
            System.out.println("Invalid starting hub.");
            return;
        }

        Set<Integer> visited = new LinkedHashSet<>();

        dfs(start, visited);

        System.out.println(
                "Hubs reachable from Central Depot: " + visited
        );

        System.out.println(
                "Total reachable hubs including depot: "
                + visited.size()
        );
    }

    void dfs(int current, Set<Integer> visited) {

        visited.add(current);

        for (int neighbour : graph.get(current)) {

            if (!visited.contains(neighbour)) {
                dfs(neighbour, visited);
            }
        }
    }

    public static void main(String[] args) {

        Task3HubGraph logistics = new Task3HubGraph();

        logistics.addHub(1);
        logistics.addHub(2);
        logistics.addHub(3);
        logistics.addHub(4);
        logistics.addHub(5);
        logistics.addHub(6);
        logistics.addHub(7);
        logistics.addHub(8);
        logistics.addHub(9);
        logistics.addHub(10);

        logistics.addRoute(1, 2);
        logistics.addRoute(1, 3);
        logistics.addRoute(2, 4);
        logistics.addRoute(2, 5);
        logistics.addRoute(3, 6);
        logistics.addRoute(4, 7);
        logistics.addRoute(5, 8);
        logistics.addRoute(6, 8);
        logistics.addRoute(7, 9);
        logistics.addRoute(8, 9);
        logistics.addRoute(8, 10);

        logistics.displayGraph();

        logistics.shortestRouteBFS(1, 10);

        logistics.reachableHubsDFS(1);

        System.out.println("\n===== INVALID HUB TEST =====");

        logistics.shortestRouteBFS(1, 15);

        System.out.println("\n===== EMPTY GRAPH TEST =====");

        Task3HubGraph emptyGraph = new Task3HubGraph();

        emptyGraph.reachableHubsDFS(1);
        emptyGraph.shortestRouteBFS(1, 10);

        System.out.println("\n===== DISCONNECTED HUB TEST =====");

        logistics.addHub(11);

        logistics.shortestRouteBFS(1, 11);
    }
}

//Output:
//	
//	===== LOGISTICS ADJACENCY LIST =====
//	1 -> [2, 3]
//	2 -> [1, 4, 5]
//	3 -> [1, 6]
//	4 -> [2, 7]
//	5 -> [2, 8]
//	6 -> [3, 8]
//	7 -> [4, 9]
//	8 -> [5, 6, 9, 10]
//	9 -> [7, 8]
//	10 -> [8]
//
//	===== SHORTEST ROUTE USING BFS =====
//	Shortest route: [1, 2, 5, 8, 10]
//	Minimum number of hops: 4
//
//	===== REACHABLE HUBS USING DFS =====
//	Hubs reachable from Central Depot: [1, 2, 4, 7, 9, 8, 5, 6, 3, 10]
//	Total reachable hubs including depot: 10
//
//	===== INVALID HUB TEST =====
//
//	===== SHORTEST ROUTE USING BFS =====
//	Invalid hub code.
//
//	===== EMPTY GRAPH TEST =====
//
//	===== REACHABLE HUBS USING DFS =====
//	Invalid starting hub.
//
//	===== SHORTEST ROUTE USING BFS =====
//	Invalid hub code.
//
//	===== DISCONNECTED HUB TEST =====
//
//	===== SHORTEST ROUTE USING BFS =====
//	No route available.
