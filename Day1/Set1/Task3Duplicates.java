
package com.retail;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task3Duplicates {

    public static String createKey(Order order) {

        LocalDateTime time = order.getCreatedAt();

        LocalDateTime minute =
                time.withSecond(0).withNano(0);

        return order.getCustomerId() + "|"
                + String.format("%.2f", order.getAmount())
                + "|" + minute;
    }

    public static void detectDuplicates(
            ArrayList<Order> orders) {

        Map<String, Order> orderMap = new HashMap<>();

        Set<String> duplicateKeys = new HashSet<>();

        int duplicateCount = 0;

        System.out.println("\n--- DUPLICATE ORDERS ---");

        for (Order order : orders) {

            String key = createKey(order);

            if (orderMap.containsKey(key)) {

                if (duplicateKeys.add(key)) {

                    Order original = orderMap.get(key);

                    System.out.println("\nOriginal Order:");
                    System.out.println(original);

                    System.out.println("Duplicate Order:");
                    System.out.println(order);

                    duplicateCount++;
                }

            } else {

                orderMap.put(key, order);
            }
        }

        System.out.println("\nTotal Orders Checked: "
                + orders.size());

        System.out.println("Duplicate Groups Found: "
                + duplicateCount);
    }
    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" TASK 3 - DUPLICATE DETECTION");
        System.out.println("==================================");

        OrderLoader.generateCSV("orders.csv");

        ArrayList<Order> orders =
                OrderLoader.loadOrders("orders.csv");

        System.out.println("Total Orders Loaded: "
                + orders.size());

        long start = System.nanoTime();

        detectDuplicates(orders);

        long end = System.nanoTime();

        System.out.println("\nExecution Time: "
                + (end - start) + " ns");

        System.out.println("\n--- COMPLEXITY ---");

        System.out.println("Time Complexity: O(n) average");

        System.out.println("Space Complexity: O(n)");

        System.out.println("Data Structures: HashMap and HashSet");
    }
}

// Output:

// ==================================
//  TASK 3 - DUPLICATE DETECTION
// ==================================
// Existing CSV file found.
// Total Orders Loaded: 50000

// --- DUPLICATE ORDERS ---

// Original Order:
// Order ID: 100001 | Customer ID: 500 | Amount: 100.00 | Created At: 2026-12-20T10:00
// Duplicate Order:
// Order ID: 100002 | Customer ID: 500 | Amount: 100.00 | Created At: 2026-12-20T10:00

// Original Order:
// Order ID: 101001 | Customer ID: 1500 | Amount: 100.00 | Created At: 2026-12-21T02:40
// Duplicate Order:
// Order ID: 101002 | Customer ID: 1500 | Amount: 100.00 | Created At: 2026-12-21T02:40

// Original Order:
// Order ID: 102001 | Customer ID: 2500 | Amount: 100.00 | Created At: 2026-12-21T19:20
// Duplicate Order:
// Order ID: 102002 | Customer ID: 2500 | Amount: 100.00 | Created At: 2026-12-21T19:20

// Original Order:
// Order ID: 103001 | Customer ID: 3500 | Amount: 100.00 | Created At: 2026-12-22T12:00
// Duplicate Order:
// Order ID: 103002 | Customer ID: 3500 | Amount: 100.00 | Created At: 2026-12-22T12:00

// Original Order:
// Order ID: 104001 | Customer ID: 4500 | Amount: 100.00 | Created At: 2026-12-23T04:40
// Duplicate Order:
// Order ID: 104002 | Customer ID: 4500 | Amount: 100.00 | Created At: 2026-12-23T04:40

// Original Order:
// Order ID: 105001 | Customer ID: 500 | Amount: 100.00 | Created At: 2026-12-23T21:20
// Duplicate Order:
// Order ID: 105002 | Customer ID: 500 | Amount: 100.00 | Created At: 2026-12-23T21:20

// Original Order:
// Order ID: 106001 | Customer ID: 1500 | Amount: 100.00 | Created At: 2026-12-24T14:00
// Duplicate Order:
// Order ID: 106002 | Customer ID: 1500 | Amount: 100.00 | Created At: 2026-12-24T14:00

// Original Order:
// Order ID: 107001 | Customer ID: 2500 | Amount: 100.00 | Created At: 2026-12-25T06:40
// Duplicate Order:
// Order ID: 107002 | Customer ID: 2500 | Amount: 100.00 | Created At: 2026-12-25T06:40

// Original Order:
// Order ID: 108001 | Customer ID: 3500 | Amount: 100.00 | Created At: 2026-12-25T23:20
// Duplicate Order:
// Order ID: 108002 | Customer ID: 3500 | Amount: 100.00 | Created At: 2026-12-25T23:20

// Original Order:
// Order ID: 109001 | Customer ID: 4500 | Amount: 100.00 | Created At: 2026-12-26T16:00
// Duplicate Order:
// Order ID: 109002 | Customer ID: 4500 | Amount: 100.00 | Created At: 2026-12-26T16:00

// Original Order:
// Order ID: 110001 | Customer ID: 500 | Amount: 100.00 | Created At: 2026-12-27T08:40
// Duplicate Order:
// Order ID: 110002 | Customer ID: 500 | Amount: 100.00 | Created At: 2026-12-27T08:40

// Original Order:
// Order ID: 111001 | Customer ID: 1500 | Amount: 100.00 | Created At: 2026-12-28T01:20
// Duplicate Order:
// Order ID: 111002 | Customer ID: 1500 | Amount: 100.00 | Created At: 2026-12-28T01:20

// Original Order:
// Order ID: 112001 | Customer ID: 2500 | Amount: 100.00 | Created At: 2026-12-28T18:00
// Duplicate Order:
// Order ID: 112002 | Customer ID: 2500 | Amount: 100.00 | Created At: 2026-12-28T18:00

// Original Order:
// Order ID: 113001 | Customer ID: 3500 | Amount: 100.00 | Created At: 2026-12-29T10:40
// Duplicate Order:
// Order ID: 113002 | Customer ID: 3500 | Amount: 100.00 | Created At: 2026-12-29T10:40

// Original Order:
// Order ID: 114001 | Customer ID: 4500 | Amount: 100.00 | Created At: 2026-12-30T03:20
// Duplicate Order:
// Order ID: 114002 | Customer ID: 4500 | Amount: 100.00 | Created At: 2026-12-30T03:20

// Original Order:
// Order ID: 115001 | Customer ID: 500 | Amount: 100.00 | Created At: 2026-12-30T20:00
// Duplicate Order:
// Order ID: 115002 | Customer ID: 500 | Amount: 100.00 | Created At: 2026-12-30T20:00

// Original Order:
// Order ID: 116001 | Customer ID: 1500 | Amount: 100.00 | Created At: 2026-12-31T12:40
// Duplicate Order:
// Order ID: 116002 | Customer ID: 1500 | Amount: 100.00 | Created At: 2026-12-31T12:40

// Original Order:
// Order ID: 117001 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-01T05:20
// Duplicate Order:
// Order ID: 117002 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-01T05:20

// Original Order:
// Order ID: 118001 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-01T22:00
// Duplicate Order:
// Order ID: 118002 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-01T22:00

// Original Order:
// Order ID: 119001 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-02T14:40
// Duplicate Order:
// Order ID: 119002 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-02T14:40

// Original Order:
// Order ID: 120001 | Customer ID: 500 | Amount: 100.00 | Created At: 2027-01-03T07:20
// Duplicate Order:
// Order ID: 120002 | Customer ID: 500 | Amount: 100.00 | Created At: 2027-01-03T07:20

// Original Order:
// Order ID: 121001 | Customer ID: 1500 | Amount: 100.00 | Created At: 2027-01-04T00:00
// Duplicate Order:
// Order ID: 121002 | Customer ID: 1500 | Amount: 100.00 | Created At: 2027-01-04T00:00

// Original Order:
// Order ID: 122001 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-04T16:40
// Duplicate Order:
// Order ID: 122002 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-04T16:40

// Original Order:
// Order ID: 123001 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-05T09:20
// Duplicate Order:
// Order ID: 123002 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-05T09:20

// Original Order:
// Order ID: 124001 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-06T02:00
// Duplicate Order:
// Order ID: 124002 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-06T02:00

// Original Order:
// Order ID: 125001 | Customer ID: 500 | Amount: 100.00 | Created At: 2027-01-06T18:40
// Duplicate Order:
// Order ID: 125002 | Customer ID: 500 | Amount: 100.00 | Created At: 2027-01-06T18:40

// Original Order:
// Order ID: 126001 | Customer ID: 1500 | Amount: 100.00 | Created At: 2027-01-07T11:20
// Duplicate Order:
// Order ID: 126002 | Customer ID: 1500 | Amount: 100.00 | Created At: 2027-01-07T11:20

// Original Order:
// Order ID: 127001 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-08T04:00
// Duplicate Order:
// Order ID: 127002 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-08T04:00

// Original Order:
// Order ID: 128001 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-08T20:40
// Duplicate Order:
// Order ID: 128002 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-08T20:40

// Original Order:
// Order ID: 129001 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-09T13:20
// Duplicate Order:
// Order ID: 129002 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-09T13:20

// Original Order:
// Order ID: 130001 | Customer ID: 500 | Amount: 100.00 | Created At: 2027-01-10T06:00
// Duplicate Order:
// Order ID: 130002 | Customer ID: 500 | Amount: 100.00 | Created At: 2027-01-10T06:00

// Original Order:
// Order ID: 131001 | Customer ID: 1500 | Amount: 100.00 | Created At: 2027-01-10T22:40
// Duplicate Order:
// Order ID: 131002 | Customer ID: 1500 | Amount: 100.00 | Created At: 2027-01-10T22:40

// Original Order:
// Order ID: 132001 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-11T15:20
// Duplicate Order:
// Order ID: 132002 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-11T15:20

// Original Order:
// Order ID: 133001 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-12T08:00
// Duplicate Order:
// Order ID: 133002 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-12T08:00

// Original Order:
// Order ID: 134001 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-13T00:40
// Duplicate Order:
// Order ID: 134002 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-13T00:40

// Original Order:
// Order ID: 135001 | Customer ID: 500 | Amount: 100.00 | Created At: 2027-01-13T17:20
// Duplicate Order:
// Order ID: 135002 | Customer ID: 500 | Amount: 100.00 | Created At: 2027-01-13T17:20

// Original Order:
// Order ID: 136001 | Customer ID: 1500 | Amount: 100.00 | Created At: 2027-01-14T10:00
// Duplicate Order:
// Order ID: 136002 | Customer ID: 1500 | Amount: 100.00 | Created At: 2027-01-14T10:00

// Original Order:
// Order ID: 137001 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-15T02:40
// Duplicate Order:
// Order ID: 137002 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-15T02:40

// Original Order:
// Order ID: 138001 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-15T19:20
// Duplicate Order:
// Order ID: 138002 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-15T19:20

// Original Order:
// Order ID: 139001 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-16T12:00
// Duplicate Order:
// Order ID: 139002 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-16T12:00

// Original Order:
// Order ID: 140001 | Customer ID: 500 | Amount: 100.00 | Created At: 2027-01-17T04:40
// Duplicate Order:
// Order ID: 140002 | Customer ID: 500 | Amount: 100.00 | Created At: 2027-01-17T04:40

// Original Order:
// Order ID: 141001 | Customer ID: 1500 | Amount: 100.00 | Created At: 2027-01-17T21:20
// Duplicate Order:
// Order ID: 141002 | Customer ID: 1500 | Amount: 100.00 | Created At: 2027-01-17T21:20

// Original Order:
// Order ID: 142001 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-18T14:00
// Duplicate Order:
// Order ID: 142002 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-18T14:00

// Original Order:
// Order ID: 143001 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-19T06:40
// Duplicate Order:
// Order ID: 143002 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-19T06:40

// Original Order:
// Order ID: 144001 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-19T23:20
// Duplicate Order:
// Order ID: 144002 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-19T23:20

// Original Order:
// Order ID: 145001 | Customer ID: 500 | Amount: 100.00 | Created At: 2027-01-20T16:00
// Duplicate Order:
// Order ID: 145002 | Customer ID: 500 | Amount: 100.00 | Created At: 2027-01-20T16:00

// Original Order:
// Order ID: 146001 | Customer ID: 1500 | Amount: 100.00 | Created At: 2027-01-21T08:40
// Duplicate Order:
// Order ID: 146002 | Customer ID: 1500 | Amount: 100.00 | Created At: 2027-01-21T08:40

// Original Order:
// Order ID: 147001 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-22T01:20
// Duplicate Order:
// Order ID: 147002 | Customer ID: 2500 | Amount: 100.00 | Created At: 2027-01-22T01:20

// Original Order:
// Order ID: 148001 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-22T18:00
// Duplicate Order:
// Order ID: 148002 | Customer ID: 3500 | Amount: 100.00 | Created At: 2027-01-22T18:00

// Original Order:
// Order ID: 149001 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-23T10:40
// Duplicate Order:
// Order ID: 149002 | Customer ID: 4500 | Amount: 100.00 | Created At: 2027-01-23T10:40

// Total Orders Checked: 50000
// Duplicate Groups Found: 50

// Execution Time: 340142900 ns

// --- COMPLEXITY ---
// Time Complexity: O(n) average
// Space Complexity: O(n)
// Data Structures: HashMap and HashSet
