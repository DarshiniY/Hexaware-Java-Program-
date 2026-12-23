
package com.banking;

import java.util.ArrayList;

public class Task1Searching {

    public static int binarySearch(
            ArrayList<Integer> ids, int target) {

        int low = 0;
        int high = ids.size() - 1;
        int comparisons = 0;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            comparisons++;

            if (ids.get(mid) == target) {
                return comparisons;
            }

            if (ids.get(mid) < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return comparisons;
    }

    public static int linearSearch(
            ArrayList<Integer> ids, int target) {

        int comparisons = 0;

        for (int id : ids) {

            comparisons++;

            if (id == target) {
                return comparisons;
            }
        }

        return comparisons;
    }

    public static void main(String[] args) {

        String filename = "transactions.csv";

        TransactionLoader.generateCSV(filename);

        ArrayList<Transaction> transactions =
                TransactionLoader.loadTransactions(filename);

        ArrayList<Integer> ids = new ArrayList<>();

        for (Transaction transaction : transactions) {
            ids.add(transaction.getTransactionId());
        }

        int n = ids.size();

        if (n != 100000) {
            System.out.println(
                    "Expected 100,000 records, but found " + n
            );
            return;
        }

        System.out.println("Total Transactions: " + n);

        int best = Integer.MAX_VALUE;
        int worst = Integer.MIN_VALUE;
        long totalComparisons = 0;

        for (int target : ids) {

            int comparisons = binarySearch(ids, target);

            if (comparisons < best) {
                best = comparisons;
            }

            if (comparisons > worst) {
                worst = comparisons;
            }

            totalComparisons += comparisons;
        }

        double average =
                (double) totalComparisons / n;

        System.out.println("\n===== BINARY SEARCH =====");

        System.out.println("Best Case Comparisons: " + best);

        System.out.printf(
                "Average Case Comparisons: %.2f%n", average
        );

        System.out.println("Worst Case Comparisons: " + worst);

        System.out.println("\n===== LINEAR SEARCH =====");

        System.out.println("Best Case Comparisons: 1");

        System.out.printf(
                "Average Case Comparisons: %.2f%n",
                (n + 1) / 2.0
        );

        System.out.println("Worst Case Comparisons: " + n);
        
        int target = 150000;

        System.out.println("\n===== SEARCH RESULT =====");

        System.out.println(
                "Searching Transaction ID: " + target
        );

        System.out.println(
                "Binary Search Comparisons: "
                + binarySearch(ids, target)
        );

        System.out.println(
                "Linear Search Comparisons: "
                + linearSearch(ids, target)
        );
    }
}

// Output:

// CSV file already exists.
// Total Transactions: 100000

// ===== BINARY SEARCH =====
// Best Case Comparisons: 1
// Average Case Comparisons: 15.69
// Worst Case Comparisons: 17

// ===== LINEAR SEARCH =====
// Best Case Comparisons: 1
// Average Case Comparisons: 50000.50
// Worst Case Comparisons: 100000

// ===== SEARCH RESULT =====
// Searching Transaction ID: 150000
// Binary Search Comparisons: 1
// Linear Search Comparisons: 50000
