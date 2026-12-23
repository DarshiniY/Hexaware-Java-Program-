
package com.retail;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

public class Task5Refund {

    public static Map<Integer, Integer> greedyChange(
            int amount, int[] denominations) {

        Map<Integer, Integer> result = new TreeMap<>(
                (a, b) -> b - a
        );

        for (int coin : denominations) {
            int count = amount / coin;

            if (count > 0) {
                result.put(coin, count);
                amount = amount % coin;
            }
        }

        return result;
    }

    public static int[] dpChange(int amount, int[] denominations) {

        int[] dp = new int[amount + 1];
        int[] choice = new int[amount + 1];

        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {

            for (int coin : denominations) {

                if (coin <= i && dp[i - coin] != Integer.MAX_VALUE) {

                    if (dp[i - coin] + 1 < dp[i]) {
                        dp[i] = dp[i - coin] + 1;
                        choice[i] = coin;
                    }
                }
            }
        }

        if (dp[amount] == Integer.MAX_VALUE) {
            return null;
        }

        return new int[]{dp[amount], choice[amount]};
    }

    public static void printGreedyResult(
            int amount, int[] denominations) {

        System.out.println("Refund Amount: Rs. " + amount);

        Map<Integer, Integer> result =
                greedyChange(amount, denominations);

        int totalCoins = 0;

        System.out.println("Greedy Denomination Breakdown:");

        for (Map.Entry<Integer, Integer> entry : result.entrySet()) {

            System.out.println(
                    "Rs. " + entry.getKey()
                    + " x " + entry.getValue()
            );

            totalCoins += entry.getValue();
        }

        System.out.println("Total Notes/Coins: " + totalCoins);
    }

    public static void printDPResult(
            int amount, int[] denominations) {

        int[] dp = new int[amount + 1];
        int[] choice = new int[amount + 1];

        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {

            for (int coin : denominations) {

                if (coin <= i && dp[i - coin] != Integer.MAX_VALUE) {

                    if (dp[i - coin] + 1 < dp[i]) {
                        dp[i] = dp[i - coin] + 1;
                        choice[i] = coin;
                    }
                }
            }
        }

        if (dp[amount] == Integer.MAX_VALUE) {
            System.out.println("Exact refund cannot be formed.");
            return;
        }

        System.out.println("Minimum Notes/Coins: " + dp[amount]);

        System.out.println("DP Denomination Breakdown:");

        int remaining = amount;

        while (remaining > 0) {

            int coin = choice[remaining];

            System.out.println("Rs. " + coin + " x 1");

            remaining -= coin;
        }
    }

    public static void main(String[] args) {

        int[] indianDenominations =
                {500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.println("===== PART 1: INDIAN CURRENCY =====");

        printGreedyResult(1867, indianDenominations);

        int[] testDenominations = {4, 3, 1};

        int amount = 6;

        System.out.println("\n===== PART 2: GREEDY FAILURE =====");

        System.out.println("Denominations: 4, 3, 1");
        System.out.println("Refund Amount: " + amount);

        System.out.println("\nGreedy Algorithm:");

        printGreedyResult(amount, testDenominations);

        System.out.println("\nDynamic Programming:");

        printDPResult(amount, testDenominations);
    }
}

// Output:

// ===== PART 1: INDIAN CURRENCY =====
// Refund Amount: Rs. 1867
// Greedy Denomination Breakdown:
// Rs. 500 x 3
// Rs. 200 x 1
// Rs. 100 x 1
// Rs. 50 x 1
// Rs. 10 x 1
// Rs. 5 x 1
// Rs. 2 x 1
// Total Notes/Coins: 9

// ===== PART 2: GREEDY FAILURE =====
// Denominations: 4, 3, 1
// Refund Amount: 6

// Greedy Algorithm:
// Refund Amount: Rs. 6
// Greedy Denomination Breakdown:
// Rs. 4 x 1
// Rs. 1 x 2
// Total Notes/Coins: 3

// Dynamic Programming:
// Minimum Notes/Coins: 2
// DP Denomination Breakdown:
// Rs. 3 x 1
// Rs. 3 x 1
