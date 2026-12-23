
package com.banking;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Task3Duplicates {

    public static String createKey(Transaction transaction) {

        return transaction.getAccountId()
                + "|"
                + Double.toString(transaction.getAmount())
                + "|"
                + transaction.getMerchant();
    }

    public static void detectDuplicates(
            ArrayList<Transaction> transactions) {

        Map<String, ArrayList<Transaction>> transactionMap =
                new HashMap<>();

        int duplicateCount = 0;

        System.out.println("===== DUPLICATE TRANSACTION REPORT =====");

        for (Transaction current : transactions) {

            String key = createKey(current);

            ArrayList<Transaction> previousTransactions =
                    transactionMap.get(key);

            if (previousTransactions != null) {

                for (Transaction previous : previousTransactions) {

                    long seconds = Math.abs(
                            Duration.between(
                                    previous.getPostingDate(),
                                    current.getPostingDate()
                            ).getSeconds()
                    );

                    if (seconds <= 60) {

                        duplicateCount++;

                        if (duplicateCount <= 10) {

                            System.out.println("\nDuplicate Found:");

                            System.out.println(
                                    "Original: " + previous
                            );

                            System.out.println(
                                    "Duplicate: " + current
                            );

                            System.out.println(
                                    "Time Difference: "
                                    + seconds + " seconds"
                            );
                        }
                    }
                }
            }

            if (previousTransactions == null) {

                previousTransactions = new ArrayList<>();

                transactionMap.put(key, previousTransactions);
            }

            previousTransactions.add(current);
        }

        System.out.println("\n===== SUMMARY =====");

        System.out.println(
                "Total Transactions Checked: " + transactions.size()
        );

        System.out.println(
                "Duplicate Pairs Found: " + duplicateCount
        );

        System.out.println(
                "Duplicate Details Printed: "
                + Math.min(duplicateCount, 10)
        );
    }

    public static void main(String[] args) {

        String filename = "transactions.csv";

        TransactionLoader.generateCSV(filename);

        ArrayList<Transaction> transactions =
                TransactionLoader.loadTransactions(filename);

        if (transactions.size() != 100000) {

            System.out.println(
                    "Expected 100,000 transactions. Found: "
                    + transactions.size()
            );

            return;
        }

        System.out.println(
                "Total Transactions: " + transactions.size()
        );

        detectDuplicates(transactions);
    }
}
