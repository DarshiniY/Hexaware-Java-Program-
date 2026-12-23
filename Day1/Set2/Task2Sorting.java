
package com.banking;

import java.util.ArrayList;
import java.util.Comparator;

public class Task2Sorting {
	
    public static void insertionSort(
            ArrayList<Transaction> transactions) {

        int n = transactions.size();

        for (int i = 1; i < n; i++) {

            Transaction key = transactions.get(i);

            int j = i - 1;

            while (j >= 0 &&
                    transactions.get(j).getPostingDate()
                    .isAfter(key.getPostingDate())) {

                transactions.set(j + 1, transactions.get(j));

                j--;
            }

            transactions.set(j + 1, key);
        }
    }

    public static void mergeSort(
            ArrayList<Transaction> transactions,
            int left, int right) {

        if (left < right) {

            int mid = left + (right - left) / 2;

            mergeSort(transactions, left, mid);

            mergeSort(transactions, mid + 1, right);

            merge(transactions, left, mid, right);
        }
    }

    public static void merge(
            ArrayList<Transaction> transactions,
            int left, int mid, int right) {

        ArrayList<Transaction> temp = new ArrayList<>();

        int i = left;
        int j = mid + 1;

        while (i <= mid && j <= right) {

            if (!transactions.get(i).getPostingDate()
                    .isAfter(transactions.get(j).getPostingDate())) {

                temp.add(transactions.get(i));
                i++;

            } else {

                temp.add(transactions.get(j));
                j++;
            }
        }

        while (i <= mid) {
            temp.add(transactions.get(i));
            i++;
        }

        while (j <= right) {
            temp.add(transactions.get(j));
            j++;
        }

        for (int k = 0; k < temp.size(); k++) {
            transactions.set(left + k, temp.get(k));
        }
    }

    public static void display(
            ArrayList<Transaction> transactions) {

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    public static void main(String[] args) {

        String filename = "transactions.csv";

        TransactionLoader.generateCSV(filename);

        ArrayList<Transaction> allTransactions =
                TransactionLoader.loadTransactions(filename);

        if (allTransactions.size() != 100000) {
            System.out.println("100,000 transactions required.");
            return;
        }

        int selectedAccountId = 5001;

        ArrayList<Transaction> statement =
                new ArrayList<>();

        for (Transaction transaction : allTransactions) {

            if (transaction.getAccountId() == selectedAccountId) {
                statement.add(transaction);
            }
        }

        System.out.println("Account ID: " + selectedAccountId);

        System.out.println(
                "Total Statement Transactions: " + statement.size()
        );

        ArrayList<Transaction> insertionList =
                new ArrayList<>(statement);

        ArrayList<Transaction> mergeList =
                new ArrayList<>(statement);

        long start = System.nanoTime();

        insertionSort(insertionList);

        long insertionTime =
                System.nanoTime() - start;

        System.out.println("\n===== INSERTION SORT =====");

        display(insertionList);

        System.out.println(
                "Execution Time: " + insertionTime + " ns"
        );

        start = System.nanoTime();

        mergeSort(mergeList, 0, mergeList.size() - 1);

        long mergeTime =
                System.nanoTime() - start;

        System.out.println("\n===== MERGE SORT =====");

        display(mergeList);

        System.out.println(
                "Execution Time: " + mergeTime + " ns"
        );

        boolean sameOrder = true;

        for (int i = 0; i < insertionList.size(); i++) {

            if (insertionList.get(i).getTransactionId()
                    != mergeList.get(i).getTransactionId()) {

                sameOrder = false;
                break;
            }
        }

        System.out.println("\n===== COMPARISON =====");

        System.out.println(
                "Both sorting results match: " + sameOrder
        );

        System.out.println(
                "Insertion Sort: O(n^2) average and worst case"
        );

        System.out.println(
                "Merge Sort: O(n log n) in all cases"
        );
    }
}
