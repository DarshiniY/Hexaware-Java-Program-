package com.ecommerce;

import java.util.*;

public class Task3DeploymentGraph {

    Map<String, List<String>> graph = new LinkedHashMap<>();

    void addService(String service) {
        graph.putIfAbsent(service, new ArrayList<>());
    }

    void addDependency(String service, String dependency) {
        addService(service);
        addService(dependency);

        graph.get(service).add(dependency);
    }

    void displayGraph() {
        System.out.println("===== SERVICE DEPENDENCIES =====");

        for (String service : graph.keySet()) {
            System.out.println(service + " -> " + graph.get(service));
        }
    }

    void bfs(String start) {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        queue.add(start);
        visited.add(start);

        System.out.print("BFS Traversal: ");

        while (!queue.isEmpty()) {
            String current = queue.poll();

            System.out.print(current + " ");

            for (String neighbour : graph.get(current)) {
                if (!visited.contains(neighbour)) {
                    visited.add(neighbour);
                    queue.add(neighbour);
                }
            }
        }

        System.out.println();
    }

    void dfs(String current, Set<String> visited) {
        visited.add(current);

        System.out.print(current + " ");

        for (String neighbour : graph.get(current)) {
            if (!visited.contains(neighbour)) {
                dfs(neighbour, visited);
            }
        }
    }

    void displayDFS(String start) {
        Set<String> visited = new HashSet<>();

        System.out.print("DFS Traversal: ");

        dfs(start, visited);

        System.out.println();
    }

    boolean hasCycle() {
        Set<String> visited = new HashSet<>();
        Set<String> recursionStack = new HashSet<>();

        for (String service : graph.keySet()) {
            if (!visited.contains(service)) {
                if (detectCycle(service, visited, recursionStack)) {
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
                if (detectCycle(neighbour, visited, recursionStack)) {
                    return true;
                }
            } else if (recursionStack.contains(neighbour)) {
                return true;
            }
        }

        recursionStack.remove(current);

        return false;
    }

    void deploymentOrder() {

        Map<String, List<String>> reverseGraph = new HashMap<>();
        Map<String, Integer> indegree = new HashMap<>();

        for (String service : graph.keySet()) {
            reverseGraph.put(service, new ArrayList<>());
            indegree.put(service, 0);
        }

        for (String service : graph.keySet()) {
            for (String dependency : graph.get(service)) {
                reverseGraph.get(dependency).add(service);
                indegree.put(service, indegree.get(service) + 1);
            }
        }

        Queue<String> queue = new LinkedList<>();

        for (String service : indegree.keySet()) {
            if (indegree.get(service) == 0) {
                queue.add(service);
            }
        }

        List<String> order = new ArrayList<>();

        while (!queue.isEmpty()) {
            String current = queue.poll();
            order.add(current);

            for (String next : reverseGraph.get(current)) {
                indegree.put(next, indegree.get(next) - 1);

                if (indegree.get(next) == 0) {
                    queue.add(next);
                }
            }
        }

        if (order.size() != graph.size()) {
            System.out.println("Circular dependency detected.");
        } else {
            System.out.println("Valid deployment order: " + order);
        }
    }

    public static void main(String[] args) {

        Task3DeploymentGraph system =
                new Task3DeploymentGraph();

        system.addDependency("Cart", "Pricing");
        system.addDependency("Cart", "Inventory");
        system.addDependency("Order", "Cart");
        system.addDependency("Order", "Payment");
        system.addDependency("Notification", "Order");

        system.displayGraph();

        System.out.println("\n===== GRAPH TRAVERSALS =====");

        system.bfs("Cart");
        system.displayDFS("Cart");

        System.out.println("\n===== CYCLE DETECTION =====");

        if (system.hasCycle()) {
            System.out.println("Circular dependency found.");
        } else {
            System.out.println("No circular dependency found.");
        }

        System.out.println("\n===== DEPLOYMENT ORDER =====");

        system.deploymentOrder();

        System.out.println("\n===== TESTING CIRCULAR DEPENDENCY =====");

        system.addDependency("Pricing", "Notification");

        if (system.hasCycle()) {
            System.out.println("Circular dependency found.");
        } else {
            System.out.println("No circular dependency found.");
        }

        system.deploymentOrder();
    }
}

//Output:

//===== SERVICE DEPENDENCIES =====
//Cart -> [Pricing, Inventory]
//Pricing -> []
//Inventory -> []
//Order -> [Cart, Payment]
//Payment -> []
//Notification -> [Order]
//
//===== GRAPH TRAVERSALS =====
//BFS Traversal: Cart Pricing Inventory 
//DFS Traversal: Cart Pricing Inventory 
//
//===== CYCLE DETECTION =====
//No circular dependency found.
//
//===== DEPLOYMENT ORDER =====
//Valid deployment order: [Payment, Pricing, Inventory, Cart, Order, Notification]
//
//===== TESTING CIRCULAR DEPENDENCY =====
//Circular dependency found.
//Circular dependency detected.
