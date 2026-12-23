
package com.banking;

import java.util.ArrayList;

public class Task5MinMax {

    static class MinMaxResult {

        double min;
        double max;

        MinMaxResult(double min, double max) {
            this.min = min;
            this.max = max;
        }
    }

    static long bruteComparisons = 0;
    static long divideComparisons = 0;

    public static MinMaxResult bruteForce(
            ArrayList<Transaction> transactions) {

        if (transactions.isEmpty()) {
            return null;
        }

        double min = transactions.get(0).getAmount();
        double max = transactions.get(0).getAmount();

        for (int i = 1; i < transactions.size(); i++) {

            double amount = transactions.get(i).getAmount();

            bruteComparisons++;

            if (amount < min) {
                min = amount;
            }

            bruteComparisons++;

            if (amount > max) {
                max = amount;
            }
        }

        return new MinMaxResult(min, max);
    }


    public static MinMaxResult divideAndConquer(
            ArrayList<Transaction> transactions,
            int left, int right) {

        if (left == right) {

            double amount =
                    transactions.get(left).getAmount();

            return new MinMaxResult(amount, amount);
        }

        if (right == left + 1) {

            double first =
                    transactions.get(left).getAmount();

            double second =
                    transactions.get(right).getAmount();

            divideComparisons++;

            if (first < second) {

                return new MinMaxResult(first, second);

            } else {

                return new MinMaxResult(second, first);
            }
        }

        int mid = left + (right - left) / 2;

        MinMaxResult leftResult =
                divideAndConquer(transactions, left, mid);

        MinMaxResult rightResult =
                divideAndConquer(transactions, mid + 1, right);

        divideComparisons++;

        double min = Math.min(
                leftResult.min,
                rightResult.min
        );

        divideComparisons++;

        double max = Math.max(
                leftResult.max,
                rightResult.max
        );

        return new MinMaxResult(min, max);
    }

    public static void main(String[] args) {

        String filename = "transactions.csv";

        TransactionLoader.generateCSV(filename);

        ArrayList<Transaction> transactions =
                TransactionLoader.loadTransactions(filename);

        if (transactions.isEmpty()) {

            System.out.println("No transactions found.");
            return;
        }

        System.out.println(
                "Total Transactions: " + transactions.size()
        );

        long start = System.nanoTime();

        MinMaxResult bruteResult =
                bruteForce(transactions);

        long bruteTime =
                System.nanoTime() - start;

        System.out.println("\n===== BRUTE FORCE =====");

        System.out.println(
                "Lowest Amount: Rs. " + bruteResult.min
        );

        System.out.println(
                "Highest Amount: Rs. " + bruteResult.max
        );

        System.out.println(
                "Comparisons: " + bruteComparisons
        );

        System.out.println(
                "Execution Time: " + bruteTime + " ns"
        );


        start = System.nanoTime();

        MinMaxResult divideResult =
                divideAndConquer(
                        transactions,
                        0,
                        transactions.size() - 1
                );

        long divideTime =
                System.nanoTime() - start;

        System.out.println("\n===== DIVIDE AND CONQUER =====");

        System.out.println(
                "Lowest Amount: Rs. " + divideResult.min
        );

        System.out.println(
                "Highest Amount: Rs. " + divideResult.max
        );

        System.out.println(
                "Comparisons: " + divideComparisons
        );

        System.out.println(
                "Execution Time: " + divideTime + " ns"
        );


        System.out.println("\n===== FINAL COMPARISON =====");

        System.out.println(
                "Brute Force Result Matches: "
                + (bruteResult.min == divideResult.min
                && bruteResult.max == divideResult.max)
        );

        System.out.println(
                "Brute Force Comparisons: " + bruteComparisons
        );

        System.out.println(
                "Divide and Conquer Comparisons: "
                + divideComparisons
        );
    }
}

// Output:

// CSV file already exists.
// Total Transactions: 100000

// ===== BRUTE FORCE =====
// Lowest Amount: Rs. 101.0
// Highest Amount: Rs. 5099.0
// Comparisons: 199998
// Execution Time: 13573000 ns

// ===== DIVIDE AND CONQUER =====
// Lowest Amount: Rs. 101.0
// Highest Amount: Rs. 5099.0
// Comparisons: 165534
// Execution Time: 10082400 ns

// ===== FINAL COMPARISON =====
// Brute Force Result Matches: true
// Brute Force Comparisons: 199998
// Divide and Conquer Comparisons: 165534

