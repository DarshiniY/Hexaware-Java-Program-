package com.retail;

import java.io.*;
import java.util.*;

public class Task1Searching {

    static class Order {
        int orderId;
        String customerId;
        double amount;
        String createdAt;

        Order(int id, String customer, double amount, String time) {
            this.orderId = id;
            this.customerId = customer;
            this.amount = amount;
            this.createdAt = time;
        }

        public String toString() {
            return orderId + " | " + customerId + " | "
                    + amount + " | " + createdAt;
        }
    }

    static ArrayList<Order> loadOrders() {

        ArrayList<Order> orders = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader("orders.csv"))) {

            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                orders.add(new Order(
                    Integer.parseInt(data[0]),
                    data[1],
                    Double.parseDouble(data[2]),
                    data[3]
                ));
            }

        } catch (Exception e) {
            System.out.println("CSV Error: " + e.getMessage());
        }

        return orders;
    }

    // Linear Search
    static Order linearSearch(ArrayList<Order> orders, int target) {

        int comparisons = 0;

        for (Order o : orders) {

            comparisons++;

            if (o.orderId == target) {
                System.out.println("Linear Comparisons: " + comparisons);
                return o;
            }
        }

        System.out.println("Linear Comparisons: " + comparisons);
        return null;
    }

    static Order binarySearch(ArrayList<Order> orders, int target) {

        int low = 0;
        int high = orders.size() - 1;
        int comparisons = 0;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            comparisons++;

            if (orders.get(mid).orderId == target) {

                System.out.println("Binary Comparisons: " + comparisons);
                return orders.get(mid);
            }

            if (orders.get(mid).orderId < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Binary Comparisons: " + comparisons);
        return null;
    }

    public static void main(String[] args) {

        ArrayList<Order> orders = loadOrders();

        System.out.println("Total Orders: " + orders.size());

        if (orders.isEmpty()) {
            System.out.println("No orders loaded.");
            return;
        }

        int target = orders.get(orders.size() - 1).orderId;

        long start = System.nanoTime();
        Order result1 = linearSearch(orders, target);
        long end = System.nanoTime();

        System.out.println("\nLinear Search Result: " + result1);
        System.out.println("Time: " + (end - start) + " ns");

        orders.sort(Comparator.comparingInt(o -> o.orderId));

        start = System.nanoTime();
        Order result2 = binarySearch(orders, target);
        end = System.nanoTime();

        System.out.println("\nBinary Search Result: " + result2);
        System.out.println("Time: " + (end - start) + " ns");
    }
}
