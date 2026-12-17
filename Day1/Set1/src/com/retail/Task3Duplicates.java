
package com.retail;

import java.io.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Task3Duplicates {

    static class Order {
        int orderId;
        String customerId;
        BigDecimal amount;
        LocalDateTime createdAt;

        Order(int id, String customer, BigDecimal amount,
              LocalDateTime time) {

            this.orderId = id;
            this.customerId = customer;
            this.amount = amount;
            this.createdAt = time;
        }
    }

    static ArrayList<Order> loadOrders() {

        ArrayList<Order> orders = new ArrayList<>();

        try (BufferedReader br =
                new BufferedReader(new FileReader("orders.csv"))) {

            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                orders.add(new Order(
                    Integer.parseInt(data[0]),
                    data[1],
                    new BigDecimal(data[2]).setScale(2),
                    LocalDateTime.parse(data[3])
                ));
            }

        } catch (Exception e) {
            System.out.println("CSV Error: " + e.getMessage());
        }

        return orders;
    }

    static void detectDuplicates(ArrayList<Order> orders) {

        HashSet<String> seen = new HashSet<>();

        int duplicateCount = 0;

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        System.out.println("Duplicate Orders:");

        for (Order order : orders) {

            String minute = order.createdAt.format(formatter);

            String key = order.customerId + "|" +
                         order.amount.toPlainString() + "|" +
                         minute;

            if (!seen.add(key)) {

                duplicateCount++;

                System.out.println(
                    "Duplicate Order ID: " + order.orderId +
                    ", Customer: " + order.customerId +
                    ", Amount: " + order.amount +
                    ", Minute: " + minute
                );
            }
        }

        System.out.println("\nTotal Duplicates: " + duplicateCount);
    }

    public static void main(String[] args) {

        ArrayList<Order> orders = loadOrders();

        System.out.println("Total Orders: " + orders.size());

        if (orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        detectDuplicates(orders);
    }
}
