
package com.retail;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class OrderManager {

    public static List<Order> loadOrders(String filename)
            throws IOException {

        List<Order> orders = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(filename))) {

            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                if (data.length != 4) {
                    continue;
                }

                int orderId = Integer.parseInt(data[0].trim());
                int customerId = Integer.parseInt(data[1].trim());
                double amount = Double.parseDouble(data[2].trim());

                LocalDateTime createdAt =
                        LocalDateTime.parse(data[3].trim());

                orders.add(new Order(
                        orderId, customerId, amount, createdAt));
            }
        }

        return orders;
    }

    public static Order linearSearch(List<Order> orders, int id) {

        for (Order order : orders) {
            if (order.getOrderId() == id) {
                return order;
            }
        }

        return null;
    }

    public static Order binarySearch(List<Order> orders, int id) {

        int low = 0;
        int high = orders.size() - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int currentId = orders.get(mid).getOrderId();

            if (currentId == id) {
                return orders.get(mid);
            } else if (currentId < id) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return null;
    }

    public static void bubbleSort(List<Order> orders,
                                  boolean showTrace) {

        int n = orders.size();

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (orders.get(j).getAmount()
                        < orders.get(j + 1).getAmount()) {

                    Collections.swap(orders, j, j + 1);
                }
            }

            if (showTrace && i < 3) {

                System.out.println("Bubble Sort Pass " + (i + 1));

                for (int k = 0; k < Math.min(5, n); k++) {
                    System.out.print(
                            orders.get(k).getAmount() + " ");
                }

                System.out.println();
            }
        }
    }

    public static void mergeSort(List<Order> orders,
                                 boolean showTrace) {

        Order[] arr = orders.toArray(new Order[0]);

        int[] mergeCount = {0};

        mergeSortHelper(arr, 0, arr.length - 1,
                showTrace, mergeCount);

        orders.clear();
        Collections.addAll(orders, arr);
    }

    private static void mergeSortHelper(Order[] arr,
                                        int left,
                                        int right,
                                        boolean showTrace,
                                        int[] mergeCount) {

        if (left < right) {

            int mid = left + (right - left) / 2;

            mergeSortHelper(arr, left, mid,
                    showTrace, mergeCount);

            mergeSortHelper(arr, mid + 1, right,
                    showTrace, mergeCount);

            merge(arr, left, mid, right);

            mergeCount[0]++;

            if (showTrace && mergeCount[0] <= 3) {

                System.out.println(
                        "Merge Sort Pass " + mergeCount[0]);

                for (int i = left; i <= right; i++) {
                    System.out.print(arr[i].getAmount() + " ");
                }

                System.out.println();
            }
        }
    }

    private static void merge(Order[] arr,
                              int left,
                              int mid,
                              int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        Order[] L = new Order[n1];
        Order[] R = new Order[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }

        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {

            if (L[i].getAmount() >= R[j].getAmount()) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1) {
            arr[k++] = L[i++];
        }

        while (j < n2) {
            arr[k++] = R[j++];
        }
    }

    public static void builtInSort(List<Order> orders) {

        orders.sort(
                Comparator.comparingDouble(Order::getAmount)
                        .reversed()
        );
    }

    public static void detectDuplicates(List<Order> orders) {

        Set<String> seen = new HashSet<>();

        int duplicateCount = 0;

        for (Order order : orders) {

            LocalDateTime minute =
                    order.getCreatedAt().truncatedTo(
                            ChronoUnit.MINUTES);

            long amountInPaise =
                    Math.round(order.getAmount() * 100);

            String key = order.getCustomerId()
                    + "_" + amountInPaise
                    + "_" + minute;

            if (!seen.add(key)) {

                System.out.println(
                        "Duplicate Order Found: "
                                + order.getOrderId());

                duplicateCount++;
            }
        }

        System.out.println(
                "Total duplicate submissions: " + duplicateCount);
    }
}
