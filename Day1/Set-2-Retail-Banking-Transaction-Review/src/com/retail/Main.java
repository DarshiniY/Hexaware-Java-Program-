package com.retail;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {
            List<Transaction> transactions =
                    TransactionManager.loadTransactions("transactions.csv");

            System.out.println("RETAIL BANKING TRANSACTION REVIEW");
            System.out.println("----------------------------------");

            System.out.println("\nTASK 1: SEARCHING");

            int[] ids = new int[100000];

            for (int i = 0; i < ids.length; i++) {
                ids[i] = i + 1;
            }

            int target = 100000;

            System.out.println("Linear search comparisons: "
                    + TransactionManager.linearSearch(ids, target));

            System.out.println("Binary search comparisons: "
                    + TransactionManager.binarySearch(ids, target));

            int totalBinary = 0;
            int bestBinary = Integer.MAX_VALUE;
            int worstBinary = 0;

            for (int id : ids) {
                int count = TransactionManager.binarySearch(ids, id);
                totalBinary += count;
                bestBinary = Math.min(bestBinary, count);
                worstBinary = Math.max(worstBinary, count);
            }

            System.out.println("Binary best case: " + bestBinary);
            System.out.println("Binary average case: "
                    + (double) totalBinary / ids.length);
            System.out.println("Binary worst case: " + worstBinary);

            System.out.println("Linear best case: 1");
            System.out.println("Linear average case: "
                    + ((double) ids.length + 1) / 2);
            System.out.println("Linear worst case: " + ids.length);

            System.out.println("\nTASK 2: SORTING STATEMENTS");

            List<Transaction> insertionList =
                    new ArrayList<>(transactions);

            List<Transaction> mergeList =
                    new ArrayList<>(transactions);

            TransactionManager.insertionSort(insertionList);
            TransactionManager.mergeSort(mergeList);

            System.out.println("Insertion Sort Result:");
            for (Transaction t : insertionList) {
                System.out.println(t);
            }

            System.out.println("\nMerge Sort Result:");
            for (Transaction t : mergeList) {
                System.out.println(t);
            }

            System.out.println("\nTASK 3: DUPLICATE DETECTION");

            List<String> duplicates =
                    TransactionManager.detectDuplicates(transactions);

            if (duplicates.isEmpty()) {
                System.out.println("No duplicate transactions found.");
            } else {
                for (String duplicate : duplicates) {
                    System.out.println(duplicate);
                }
            }

            System.out.println("\nTASK 4: QUEUE AND STACK");

            MyQueue<String> reviewQueue = new MyQueue<>(10);

            reviewQueue.enqueue("Transaction 1001");
            reviewQueue.enqueue("Transaction 1003");
            reviewQueue.enqueue("Transaction 1006");

            System.out.println("Manual review order:");
            while (!reviewQueue.isEmpty()) {
                System.out.println(reviewQueue.dequeue());
            }

            MyStack<String> adjustmentStack = new MyStack<>(10);

            adjustmentStack.push("Adjustment 1001");
            adjustmentStack.push("Adjustment 1002");
            adjustmentStack.push("Adjustment 1003");

            System.out.println("Reverse last adjustment:");
            System.out.println(adjustmentStack.pop());

            Deque<String> builtInQueue = new ArrayDeque<>();
            builtInQueue.offer("Transaction 2001");
            builtInQueue.offer("Transaction 2002");

            System.out.println("Built-in queue removal: "
                    + builtInQueue.poll());

            Deque<String> builtInStack = new ArrayDeque<>();
            builtInStack.push("Adjustment A");
            builtInStack.push("Adjustment B");

            System.out.println("Built-in stack removal: "
                    + builtInStack.pop());

            System.out.println("\nTASK 5: HIGHEST AND LOWEST AMOUNT");

            double[] brute =
                    AmountAnalyzer.bruteForce(transactions);

            double[] divide = AmountAnalyzer.divideAndConquer(
                    transactions, 0, transactions.size() - 1);

            System.out.println("Brute Force Minimum: " + brute[0]);
            System.out.println("Brute Force Maximum: " + brute[1]);

            System.out.println("Divide and Conquer Minimum: "
                    + divide[0]);
            System.out.println("Divide and Conquer Maximum: "
                    + divide[1]);

        } catch (IOException e) {
            System.out.println("Error reading transactions.csv: "
                    + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}