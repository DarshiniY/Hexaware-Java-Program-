
package com.retail;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Task2Sorting {

    public static void bubbleSort(ArrayList<Order> orders) {

        int n = orders.size();

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (orders.get(j).getAmount()
                        < orders.get(j + 1).getAmount()) {

                    Order temp = orders.get(j);

                    orders.set(j, orders.get(j + 1));

                    orders.set(j + 1, temp);
                }
            }

            if (i < 3) {

                System.out.println(
                        "Bubble Sort Pass " + (i + 1));

                displayFirstFive(orders);
            }
        }
    }


    public static void mergeSort(ArrayList<Order> orders) {

        if (orders.size() <= 1) {
            return;
        }

        int mid = orders.size() / 2;

        ArrayList<Order> left =
                new ArrayList<>(orders.subList(0, mid));

        ArrayList<Order> right =
                new ArrayList<>(orders.subList(mid, orders.size()));

        mergeSort(left);
        mergeSort(right);

        merge(orders, left, right);
    }

    public static void merge(
            ArrayList<Order> orders,
            ArrayList<Order> left,
            ArrayList<Order> right) {

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.size() && j < right.size()) {

            if (left.get(i).getAmount()
                    >= right.get(j).getAmount()) {

                orders.set(k++, left.get(i++));

            } else {

                orders.set(k++, right.get(j++));
            }
        }

        while (i < left.size()) {

            orders.set(k++, left.get(i++));
        }

        while (j < right.size()) {

            orders.set(k++, right.get(j++));
        }
    }

    public static void displayFirstFive(
            ArrayList<Order> orders) {

        int limit = Math.min(5, orders.size());

        for (int i = 0; i < limit; i++) {

            System.out.println(
                    orders.get(i).getOrderId()
                    + " - "
                    + orders.get(i).getAmount());
        }

        System.out.println();
    }

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   TASK 2 - SORTING TECHNIQUES");
        System.out.println("==================================");


        OrderLoader.generateCSV("orders.csv");

        ArrayList<Order> original =
                OrderLoader.loadOrders("orders.csv");

        if (original.size() < 10000) {

            System.out.println(
                    "At least 10,000 records required.");

            return;
        }


        ArrayList<Order> bubbleOrders =
                new ArrayList<>(original.subList(0, 10000));

        ArrayList<Order> mergeOrders =
                new ArrayList<>(original.subList(0, 10000));

        ArrayList<Order> builtInOrders =
                new ArrayList<>(original.subList(0, 10000));

        System.out.println("Dataset size: "
                + bubbleOrders.size());

        System.out.println("\n--- BUBBLE SORT ---");

        long bubbleStart = System.nanoTime();

        bubbleSort(bubbleOrders);

        long bubbleEnd = System.nanoTime();

        System.out.println("Bubble Sort Time: "
                + (bubbleEnd - bubbleStart) + " ns");

        System.out.println("Final Bubble Sort Result:");

        displayFirstFive(bubbleOrders);

        System.out.println("\n--- MERGE SORT ---");

        long mergeStart = System.nanoTime();

        mergeSort(mergeOrders);

        long mergeEnd = System.nanoTime();

        System.out.println("Merge Sort Time: "
                + (mergeEnd - mergeStart) + " ns");

        System.out.println("Final Merge Sort Result:");

        displayFirstFive(mergeOrders);

        System.out.println("\n--- BUILT-IN SORT ---");

        long builtInStart = System.nanoTime();

        Collections.sort(
                builtInOrders,
                Comparator.comparingDouble(Order::getAmount)
                        .reversed()
        );

        long builtInEnd = System.nanoTime();

        System.out.println("Built-in Sort Time: "
                + (builtInEnd - builtInStart) + " ns");

        System.out.println("Final Built-in Sort Result:");

        displayFirstFive(builtInOrders);

        System.out.println("\n--- COMPLEXITY ---");

        System.out.println("Bubble Sort: O(n^2)");

        System.out.println("Merge Sort: O(n log n)");

        System.out.println("Built-in Java Sort: O(n log n)");

        System.out.println("\n--- PERFORMANCE COMPARISON ---");

        System.out.println("Bubble Sort: "
                + (bubbleEnd - bubbleStart) + " ns");

        System.out.println("Merge Sort: "
                + (mergeEnd - mergeStart) + " ns");

        System.out.println("Built-in Sort: "
                + (builtInEnd - builtInStart) + " ns");
    }
}
