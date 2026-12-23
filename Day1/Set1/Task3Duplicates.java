
package com.retail;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task3Duplicates {

    public static String createKey(Order order) {

        LocalDateTime time = order.getCreatedAt();

        LocalDateTime minute =
                time.withSecond(0).withNano(0);

        return order.getCustomerId() + "|"
                + String.format("%.2f", order.getAmount())
                + "|" + minute;
    }

    public static void detectDuplicates(
            ArrayList<Order> orders) {

        Map<String, Order> orderMap = new HashMap<>();

        Set<String> duplicateKeys = new HashSet<>();

        int duplicateCount = 0;

        System.out.println("\n--- DUPLICATE ORDERS ---");

        for (Order order : orders) {

            String key = createKey(order);

            if (orderMap.containsKey(key)) {

                if (duplicateKeys.add(key)) {

                    Order original = orderMap.get(key);

                    System.out.println("\nOriginal Order:");
                    System.out.println(original);

                    System.out.println("Duplicate Order:");
                    System.out.println(order);

                    duplicateCount++;
                }

            } else {

                orderMap.put(key, order);
            }
        }

        System.out.println("\nTotal Orders Checked: "
                + orders.size());

        System.out.println("Duplicate Groups Found: "
                + duplicateCount);
    }
    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" TASK 3 - DUPLICATE DETECTION");
        System.out.println("==================================");

        OrderLoader.generateCSV("orders.csv");

        ArrayList<Order> orders =
                OrderLoader.loadOrders("orders.csv");

        System.out.println("Total Orders Loaded: "
                + orders.size());

        long start = System.nanoTime();

        detectDuplicates(orders);

        long end = System.nanoTime();

        System.out.println("\nExecution Time: "
                + (end - start) + " ns");

        System.out.println("\n--- COMPLEXITY ---");

        System.out.println("Time Complexity: O(n) average");

        System.out.println("Space Complexity: O(n)");

        System.out.println("Data Structures: HashMap and HashSet");
    }
}
