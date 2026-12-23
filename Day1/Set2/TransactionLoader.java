
package com.banking;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class TransactionLoader {

    public static final int TOTAL_TRANSACTIONS = 100000;

    public static void generateCSV(String filename) {

        File file = new File(filename);

        if (file.exists()) {
            System.out.println("CSV file already exists.");
            return;
        }

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(file))) {

            writer.write("transactionId,accountId,amount,merchant,postingDate");
            writer.newLine();

            LocalDateTime baseTime =
                    LocalDateTime.of(2026, 12, 22, 9, 0);


			for (int i = 1; i <= TOTAL_TRANSACTIONS; i++) {
			
			    int transactionId = 100000 + i;
			
			    int accountId = 5000 + (i % 10000);
			    double amount = 100 + (i % 5000);
			    String merchant = "Merchant" + (i % 100);
			
			    LocalDateTime postingDate = baseTime.plusMinutes(i);
			
			    if (i % 1000 == 0) {
			
			        accountId = 5000 + ((i - 1) % 10000);
			        amount = 100 + ((i - 1) % 5000);
			        merchant = "Merchant" + ((i - 1) % 100);
			
			        postingDate = baseTime.plusMinutes(i - 1)
			                              .plusSeconds(30);
			    }
			
			    writer.write(
			            transactionId + ","
			            + accountId + ","
			            + amount + ","
			            + merchant + ","
			            + postingDate
			    );
			
			    writer.newLine();
			}

            System.out.println("100,000 transactions generated.");

        } catch (IOException e) {
            System.out.println("Error generating CSV: " + e.getMessage());
        }
    }

    public static ArrayList<Transaction> loadTransactions(
            String filename) {

        ArrayList<Transaction> transactions = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filename))) {

            String line;
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int transactionId = Integer.parseInt(data[0]);
                int accountId = Integer.parseInt(data[1]);
                double amount = Double.parseDouble(data[2]);
                String merchant = data[3];

                LocalDateTime postingDate =
                        LocalDateTime.parse(data[4]);

                transactions.add(
                        new Transaction(
                                transactionId,
                                accountId,
                                amount,
                                merchant,
                                postingDate
                        )
                );
            }

        } catch (IOException e) {
            System.out.println("Error reading CSV: " + e.getMessage());
        }

        return transactions;
    }
}
