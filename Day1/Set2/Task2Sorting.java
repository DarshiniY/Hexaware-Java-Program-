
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

// Output:

// CSV file already exists.
// Account ID: 5001
// Total Statement Transactions: 10

// ===== INSERTION SORT =====
// Transaction ID: 100001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2026-12-22T09:01
// Transaction ID: 110001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2026-12-29T07:41
// Transaction ID: 120001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-01-05T06:21
// Transaction ID: 130001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-01-12T05:01
// Transaction ID: 140001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-01-19T03:41
// Transaction ID: 150001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-01-26T02:21
// Transaction ID: 160001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-02-02T01:01
// Transaction ID: 170001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-02-08T23:41
// Transaction ID: 180001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-02-15T22:21
// Transaction ID: 190001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-02-22T21:01
// Execution Time: 33600 ns

// ===== MERGE SORT =====
// Transaction ID: 100001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2026-12-22T09:01
// Transaction ID: 110001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2026-12-29T07:41
// Transaction ID: 120001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-01-05T06:21
// Transaction ID: 130001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-01-12T05:01
// Transaction ID: 140001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-01-19T03:41
// Transaction ID: 150001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-01-26T02:21
// Transaction ID: 160001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-02-02T01:01
// Transaction ID: 170001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-02-08T23:41
// Transaction ID: 180001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-02-15T22:21
// Transaction ID: 190001, Account ID: 5001, Amount: 101.0, Merchant: Merchant1, Posting Date: 2027-02-22T21:01
// Execution Time: 56400 ns

// ===== COMPARISON =====
// Both sorting results match: true
// Insertion Sort: O(n^2) average and worst case
// Merge Sort: O(n log n) in all cases
