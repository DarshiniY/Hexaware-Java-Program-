package com.retail;

import java.util.*;

public class Task5Refund {

    static void greedy(int amount, int[] denominations) {

        Arrays.sort(denominations);

        int count = 0;

        System.out.println("\nGreedy Approach:");

        for (int i = denominations.length - 1; i >= 0; i--) {

            while (amount >= denominations[i]) {

                amount -= denominations[i];

                count++;

                System.out.println(
                    "Selected: " + denominations[i]
                );
            }
        }

        if (amount > 0) {
            System.out.println("Exact refund not possible.");
        } else {
            System.out.println("Minimum coins selected: " + count);
        }
    }

    static void dynamicProgramming(int amount, int[] denominations) {

        int[] dp = new int[amount + 1];

        int[] selected = new int[amount + 1];

        Arrays.fill(dp, amount + 1);

        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {

            for (int coin : denominations) {

                if (coin <= i && dp[i - coin] + 1 < dp[i]) {

                    dp[i] = dp[i - coin] + 1;

                    selected[i] = coin;
                }
            }
        }

        System.out.println("\nDynamic Programming:");

        if (dp[amount] > amount) {
            System.out.println("Exact refund not possible.");
            return;
        }

        System.out.println(
            "Minimum coins required: " + dp[amount]
        );

        System.out.print("Selected denominations: ");

        int remaining = amount;

        while (remaining > 0) {

            int coin = selected[remaining];

            System.out.print(coin + " ");

            remaining -= coin;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int refundAmount = 786;

        int[] indianCoins = {
            1, 2, 5, 10, 20, 50, 100, 200, 500
        };

        System.out.println("REFUND AMOUNT: " + refundAmount);

        greedy(refundAmount, indianCoins.clone());


        int amount = 6;

        int[] denominations = {1, 3, 4};

        System.out.println("\nGREEDY FAILURE EXAMPLE");

        System.out.println("Amount: " + amount);

        greedy(amount, denominations.clone());

        dynamicProgramming(amount, denominations);
    }
}
