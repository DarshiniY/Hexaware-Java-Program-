package com.retail;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class OrderLoader {

    public static final int TOTAL_ORDERS = 50000;

    public static void generateCSV(String filename) {

        File file = new File(filename);

        if (file.exists()) {
            System.out.println("Existing CSV file found.");
            return;
        }

        LocalDateTime baseTime =
                LocalDateTime.of(2026, 12, 20, 10, 0);

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter(file))) {

            bw.write("orderId,customerId,amount,createdAt");
            bw.newLine();

            for (int i = 0; i < TOTAL_ORDERS; i++) {

                int orderId = 100001 + i;

                int customerId;
                double amount;
                LocalDateTime createdAt;

                if (i % 1000 == 1) {

                    int previous = i - 1;

                    customerId = 500 + (previous % 5000);
                    amount = 100 + (previous % 1000) * 10.0;

                    createdAt = baseTime.plusMinutes(previous);

                } else {

                    customerId = 500 + (i % 5000);
                    amount = 100 + (i % 1000) * 10.0;

                    createdAt = baseTime.plusMinutes(i);
                }

                bw.write(orderId + "," +
                        customerId + "," +
                        String.format(java.util.Locale.US,
                                "%.2f", amount) + "," +
                        createdAt);

                bw.newLine();
            }

            System.out.println("CSV generated successfully!");

        } catch (Exception e) {
            System.out.println("CSV generation error: "
                    + e.getMessage());
        }
    }

    public static ArrayList<Order> loadOrders(String filename) {

        ArrayList<Order> orders = new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(new FileReader(filename))) {

            String line;

            br.readLine(); 

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int orderId = Integer.parseInt(data[0]);
                int customerId = Integer.parseInt(data[1]);
                double amount = Double.parseDouble(data[2]);

                LocalDateTime createdAt =
                        LocalDateTime.parse(data[3]);

                Order order = new Order(
                        orderId,
                        customerId,
                        amount,
                        createdAt
                );

                orders.add(order);
            }

        } catch (Exception e) {

            System.out.println("CSV loading error: "
                    + e.getMessage());
        }

        return orders;
    }
}
