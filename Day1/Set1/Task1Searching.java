
package com.retail;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Task1Searching {

    public static Order linearSearch(
            ArrayList<Order> orders, int targetId) {

        for (Order order : orders) {

            if (order.getOrderId() == targetId) {
                return order;
            }
        }

        return null;
    }

    public static Order binarySearch(
            ArrayList<Order> orders, int targetId) {

        int low = 0;
        int high = orders.size() - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int currentId =
                    orders.get(mid).getOrderId();

            if (currentId == targetId) {

                return orders.get(mid);

            } else if (currentId < targetId) {

                low = mid + 1;

            } else {

                high = mid - 1;
            }
        }

        return null;
    }


    public static void main(String[] args) {

        String filename = "orders.csv";

        OrderLoader.generateCSV(filename);

        ArrayList<Order> orders =
                OrderLoader.loadOrders(filename);

        System.out.println("====================================");
        System.out.println("       RETAIL ORDER DESK");
        System.out.println("       TASK 1 - SEARCHING");
        System.out.println("====================================");

        System.out.println("Total orders loaded: "
                + orders.size());

        if (orders.size() != 50000) {
            System.out.println(
                    "Expected 50,000 records. Check orders.csv.");
            return;
        }

        int targetId = 150000;

        System.out.println("\n--- LINEAR SEARCH ---");

        Order linearResult =
                linearSearch(orders, targetId);

        if (linearResult != null) {
            System.out.println(linearResult);
        } else {
            System.out.println("Order not found");
        }

        ArrayList<Order> sortedOrders =
                new ArrayList<>(orders);

        long sortStart = System.nanoTime();

        Collections.sort(
                sortedOrders,
                Comparator.comparingInt(Order::getOrderId)
        );

        long sortEnd = System.nanoTime();

        System.out.println("\nSorting time for Binary Search: "
                + (sortEnd - sortStart) + " ns");

        System.out.println("\n--- BINARY SEARCH ---");

        Order binaryResult =
                binarySearch(sortedOrders, targetId);

        if (binaryResult != null) {
            System.out.println(binaryResult);
        } else {
            System.out.println("Order not found");
        }

        int iterations = 1000;

        for (int i = 0; i < 100; i++) {

            linearSearch(orders, targetId);
            binarySearch(sortedOrders, targetId);
        }

        long checksum = 0;

        long linearStart = System.nanoTime();

        for (int i = 0; i < iterations; i++) {

            Order result =
                    linearSearch(orders, targetId);

            if (result != null) {
                checksum += result.getOrderId();
            }
        }

        long linearEnd = System.nanoTime();

        long binaryStart = System.nanoTime();

        for (int i = 0; i < iterations; i++) {

            Order result =
                    binarySearch(sortedOrders, targetId);

            if (result != null) {
                checksum += result.getOrderId();
            }
        }

        long binaryEnd = System.nanoTime();

        double linearAverage =
                (linearEnd - linearStart) / (double) iterations;

        double binaryAverage =
                (binaryEnd - binaryStart) / (double) iterations;

        System.out.println("\n--- PERFORMANCE COMPARISON ---");

        System.out.println("Dataset size: "
                + orders.size());

        System.out.println("Search iterations: "
                + iterations);

        System.out.println("Linear Search total time: "
                + (linearEnd - linearStart) + " ns");

        System.out.println("Linear Search average: "
                + linearAverage + " ns");

        System.out.println("Binary Search total time: "
                + (binaryEnd - binaryStart) + " ns");

        System.out.println("Binary Search average: "
                + binaryAverage + " ns");

        System.out.println("\nBenchmark checksum: " + checksum);

        System.out.println("\n--- COMPLEXITY ---");

        System.out.println("Linear Search: O(n)");

        System.out.println("Binary Search: O(log n)");

        System.out.println("Binary Search requires sorted data.");
    }
}


// Output:

// Existing CSV file found.
// ====================================
//        RETAIL ORDER DESK
//        TASK 1 - SEARCHING
// ====================================
// Total orders loaded: 50000

// --- LINEAR SEARCH ---
// Order ID: 150000 | Customer ID: 5499 | Amount: 10090.00 | Created At: 2027-01-24T03:19

// Sorting time for Binary Search: 7362100 ns

// --- BINARY SEARCH ---
// Order ID: 150000 | Customer ID: 5499 | Amount: 10090.00 | Created At: 2027-01-24T03:19

// --- PERFORMANCE COMPARISON ---
// Dataset size: 50000
// Search iterations: 1000
// Linear Search total time: 167096500 ns
// Linear Search average: 167096.5 ns
// Binary Search total time: 760700 ns
// Binary Search average: 760.7 ns

// Benchmark checksum: 300000000

// --- COMPLEXITY ---
// Linear Search: O(n)
// Binary Search: O(log n)
// Binary Search requires sorted data.
