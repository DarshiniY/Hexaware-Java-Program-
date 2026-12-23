package com.insurance;

import java.util.*;

public class Task3ApprovalGraph {

    Map<String, List<String>> graph = new LinkedHashMap<>();

    void addStage(String stage) {
        graph.putIfAbsent(stage, new ArrayList<>());
    }

    void addTransition(String from, String to) {
        addStage(from);
        addStage(to);

        graph.get(from).add(to);
    }

    void displayGraph() {

        System.out.println("===== CLAIM APPROVAL GRAPH =====");

        for (String stage : graph.keySet()) {
            System.out.println(stage + " -> " + graph.get(stage));
        }
    }

    void shortestPath(String source, String destination) {

        System.out.println("\n===== SHORTEST PATH USING BFS =====");

        if (!graph.containsKey(source)
                || !graph.containsKey(destination)) {

            System.out.println("Invalid approval stage.");
            return;
        }

        Queue<String> queue = new LinkedList<>();

        Map<String, String> parent = new HashMap<>();

        Set<String> visited = new HashSet<>();

        queue.add(source);
        visited.add(source);

        boolean found = false;

        while (!queue.isEmpty()) {

            String current = queue.poll();

            if (current.equals(destination)) {
                found = true;
                break;
            }

            for (String neighbour : graph.get(current)) {

                if (!visited.contains(neighbour)) {

                    visited.add(neighbour);

                    parent.put(neighbour, current);

                    queue.add(neighbour);
                }
            }
        }

        if (!found) {
            System.out.println("No path exists between these stages.");
            return;
        }

        List<String> path = new ArrayList<>();

        String current = destination;

        while (current != null) {

            path.add(current);

            current = parent.get(current);
        }

        Collections.reverse(path);

        System.out.println("Shortest path: " + path);

        System.out.println(
                "Number of transitions: " + (path.size() - 1)
        );
    }

    boolean hasCycle() {

        Set<String> visited = new HashSet<>();

        Set<String> recursionStack = new HashSet<>();

        for (String stage : graph.keySet()) {

            if (!visited.contains(stage)) {

                if (detectCycle(stage, visited, recursionStack)) {
                    return true;
                }
            }
        }

        return false;
    }

    boolean detectCycle(
            String current,
            Set<String> visited,
            Set<String> recursionStack) {

        visited.add(current);

        recursionStack.add(current);

        for (String neighbour : graph.get(current)) {

            if (!visited.contains(neighbour)) {

                if (detectCycle(
                        neighbour, visited, recursionStack)) {

                    return true;
                }

            } else if (recursionStack.contains(neighbour)) {

                return true;
            }
        }

        recursionStack.remove(current);

        return false;
    }

    public static void main(String[] args) {

        Task3ApprovalGraph approval =
                new Task3ApprovalGraph();

        approval.addTransition("Registration", "Assessment");

        approval.addTransition("Assessment", "Surveyor");

        approval.addTransition("Surveyor", "Settlement");

        approval.addTransition("Assessment", "Settlement");

        approval.displayGraph();

        approval.shortestPath("Registration", "Settlement");

        System.out.println("\n===== CYCLE DETECTION =====");

        if (approval.hasCycle()) {
            System.out.println("Circular approval loop detected.");
        } else {
            System.out.println("No circular approval loop found.");
        }

        System.out.println("\n===== INVALID STAGE TEST =====");

        approval.shortestPath("Registration", "Payment");

        System.out.println("\n===== EMPTY GRAPH TEST =====");

        Task3ApprovalGraph emptyGraph =
                new Task3ApprovalGraph();

        if (emptyGraph.hasCycle()) {
            System.out.println("Cycle detected.");
        } else {
            System.out.println("Empty graph: no cycle found.");
        }

        emptyGraph.shortestPath("Registration", "Settlement");

        System.out.println("\n===== CIRCULAR APPROVAL TEST =====");

        approval.addTransition("Settlement", "Registration");

        if (approval.hasCycle()) {
            System.out.println("Circular approval loop detected.");
        } else {
            System.out.println("No circular approval loop found.");
        }
    }
}

//Output:
//	
//	===== CLAIM APPROVAL GRAPH =====
//	Registration -> [Assessment]
//	Assessment -> [Surveyor, Settlement]
//	Surveyor -> [Settlement]
//	Settlement -> []
//
//	===== SHORTEST PATH USING BFS =====
//	Shortest path: [Registration, Assessment, Settlement]
//	Number of transitions: 2
//
//	===== CYCLE DETECTION =====
//	No circular approval loop found.
//
//	===== INVALID STAGE TEST =====
//
//	===== SHORTEST PATH USING BFS =====
//	Invalid approval stage.
//
//	===== EMPTY GRAPH TEST =====
//	Empty graph: no cycle found.
//
//	===== SHORTEST PATH USING BFS =====
//	Invalid approval stage.
//
//	===== CIRCULAR APPROVAL TEST =====
//	Circular approval loop detected.
