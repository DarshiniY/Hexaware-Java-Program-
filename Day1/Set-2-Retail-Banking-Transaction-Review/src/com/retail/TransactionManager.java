package com.retail;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionManager {

    public static List<Transaction> loadTransactions(String filename)
            throws IOException {

        List<Transaction> transactions = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                if (data.length != 5) {
                    continue;
                }

                transactions.add(new Transaction(
                        Integer.parseInt(data[0].trim()),
                        data[1].trim(),
                        Double.parseDouble(data[2].trim()),
                        data[3].trim(),
                        LocalDateTime.parse(data[4].trim())
                ));
            }
        }

        return transactions;
    }

    public static int linearSearch(int[] ids, int target) {
        int comparisons = 0;

        for (int id : ids) {
            comparisons++;

            if (id == target) {
                break;
            }
        }

        return comparisons;
    }

    public static int binarySearch(int[] ids, int target) {
        int low = 0;
        int high = ids.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;

            if (ids[mid] == target) {
                return comparisons;
            } else if (ids[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return comparisons;
    }

    public static void insertionSort(List<Transaction> list) {
        for (int i = 1; i < list.size(); i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    list.get(j).getPostingDate().isAfter(key.getPostingDate())) {
                list.set(j + 1, list.get(j));
                j--;
            }

            list.set(j + 1, key);
        }
    }

    public static void mergeSort(List<Transaction> list) {
        if (list.size() <= 1) {
            return;
        }

        int mid = list.size() / 2;

        List<Transaction> left = new ArrayList<>(list.subList(0, mid));
        List<Transaction> right = new ArrayList<>(list.subList(mid, list.size()));

        mergeSort(left);
        mergeSort(right);

        merge(left, right, list);
    }

    private static void merge(List<Transaction> left,
                              List<Transaction> right,
                              List<Transaction> result) {

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.size() && j < right.size()) {
            if (!left.get(i).getPostingDate()
                    .isAfter(right.get(j).getPostingDate())) {
                result.set(k++, left.get(i++));
            } else {
                result.set(k++, right.get(j++));
            }
        }

        while (i < left.size()) {
            result.set(k++, left.get(i++));
        }

        while (j < right.size()) {
            result.set(k++, right.get(j++));
        }
    }

    public static List<String> detectDuplicates(List<Transaction> transactions) {
        List<Transaction> sorted = new ArrayList<>(transactions);

        sorted.sort((a, b) ->
                a.getPostingDate().compareTo(b.getPostingDate()));

        Map<String, LocalDateTime> latestPosting = new HashMap<>();
        List<String> duplicates = new ArrayList<>();

        for (Transaction t : sorted) {
            String key = t.getAccountId() + "|"
                    + Math.round(t.getAmount() * 100) + "|"
                    + t.getMerchant().toLowerCase();

            LocalDateTime previous = latestPosting.get(key);

            if (previous != null &&
                    Duration.between(previous, t.getPostingDate()).getSeconds() <= 60) {
                duplicates.add("Possible duplicate transaction: "
                        + t.getTransactionId());
            }

            latestPosting.put(key, t.getPostingDate());
        }

        return duplicates;
    }
}