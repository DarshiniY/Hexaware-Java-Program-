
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

// Output:

// CSV file already exists.
// Total Transactions: 100000
// ===== DUPLICATE TRANSACTION REPORT =====

// Duplicate Found:
// Original: Transaction ID: 100999, Account ID: 5999, Amount: 1099.0, Merchant: Merchant99, Posting Date: 2026-12-23T01:39
// Duplicate: Transaction ID: 101000, Account ID: 5999, Amount: 1099.0, Merchant: Merchant99, Posting Date: 2026-12-23T01:39:30
// Time Difference: 30 seconds

// Duplicate Found:
// Original: Transaction ID: 101999, Account ID: 6999, Amount: 2099.0, Merchant: Merchant99, Posting Date: 2026-12-23T18:19
// Duplicate: Transaction ID: 102000, Account ID: 6999, Amount: 2099.0, Merchant: Merchant99, Posting Date: 2026-12-23T18:19:30
// Time Difference: 30 seconds

// Duplicate Found:
// Original: Transaction ID: 102999, Account ID: 7999, Amount: 3099.0, Merchant: Merchant99, Posting Date: 2026-12-24T10:59
// Duplicate: Transaction ID: 103000, Account ID: 7999, Amount: 3099.0, Merchant: Merchant99, Posting Date: 2026-12-24T10:59:30
// Time Difference: 30 seconds

// Duplicate Found:
// Original: Transaction ID: 103999, Account ID: 8999, Amount: 4099.0, Merchant: Merchant99, Posting Date: 2026-12-25T03:39
// Duplicate: Transaction ID: 104000, Account ID: 8999, Amount: 4099.0, Merchant: Merchant99, Posting Date: 2026-12-25T03:39:30
// Time Difference: 30 seconds

// Duplicate Found:
// Original: Transaction ID: 104999, Account ID: 9999, Amount: 5099.0, Merchant: Merchant99, Posting Date: 2026-12-25T20:19
// Duplicate: Transaction ID: 105000, Account ID: 9999, Amount: 5099.0, Merchant: Merchant99, Posting Date: 2026-12-25T20:19:30
// Time Difference: 30 seconds

// Duplicate Found:
// Original: Transaction ID: 105999, Account ID: 10999, Amount: 1099.0, Merchant: Merchant99, Posting Date: 2026-12-26T12:59
// Duplicate: Transaction ID: 106000, Account ID: 10999, Amount: 1099.0, Merchant: Merchant99, Posting Date: 2026-12-26T12:59:30
// Time Difference: 30 seconds

// Duplicate Found:
// Original: Transaction ID: 106999, Account ID: 11999, Amount: 2099.0, Merchant: Merchant99, Posting Date: 2026-12-27T05:39
// Duplicate: Transaction ID: 107000, Account ID: 11999, Amount: 2099.0, Merchant: Merchant99, Posting Date: 2026-12-27T05:39:30
// Time Difference: 30 seconds

// Duplicate Found:
// Original: Transaction ID: 107999, Account ID: 12999, Amount: 3099.0, Merchant: Merchant99, Posting Date: 2026-12-27T22:19
// Duplicate: Transaction ID: 108000, Account ID: 12999, Amount: 3099.0, Merchant: Merchant99, Posting Date: 2026-12-27T22:19:30
// Time Difference: 30 seconds

// Duplicate Found:
// Original: Transaction ID: 108999, Account ID: 13999, Amount: 4099.0, Merchant: Merchant99, Posting Date: 2026-12-28T14:59
// Duplicate: Transaction ID: 109000, Account ID: 13999, Amount: 4099.0, Merchant: Merchant99, Posting Date: 2026-12-28T14:59:30
// Time Difference: 30 seconds

// Duplicate Found:
// Original: Transaction ID: 109999, Account ID: 14999, Amount: 5099.0, Merchant: Merchant99, Posting Date: 2026-12-29T07:39
// Duplicate: Transaction ID: 110000, Account ID: 14999, Amount: 5099.0, Merchant: Merchant99, Posting Date: 2026-12-29T07:39:30
// Time Difference: 30 seconds

// ===== SUMMARY =====
// Total Transactions Checked: 100000
// Duplicate Pairs Found: 100
// Duplicate Details Printed: 10
