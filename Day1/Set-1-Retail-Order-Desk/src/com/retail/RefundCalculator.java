
package com.retail;

import java.util.Arrays;

public class RefundCalculator {

    public static void greedyRefund(int amount,
                                    int[] denominations) {

        int[] sorted = denominations.clone();

        Arrays.sort(sorted);

        int count = 0;

        System.out.println("Greedy Refund:");

        for (int i = sorted.length - 1; i >= 0; i--) {

            int notes = amount / sorted[i];

            if (notes > 0) {

                System.out.println(
                        sorted[i] + " x " + notes);

                count += notes;
                amount %= sorted[i];
            }
        }

        if (amount != 0) {
            System.out.println("Exact refund not possible");
        } else {
            System.out.println(
                    "Minimum notes/coins: " + count);
        }
    }

    public static void dpRefund(int amount,
                                int[] denominations) {

        int[] dp = new int[amount + 1];

        Arrays.fill(dp, amount + 1);

        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {

            for (int coin : denominations) {

                if (coin <= i) {

                    dp[i] = Math.min(
                            dp[i],
                            1 + dp[i - coin]
                    );
                }
            }
        }

        if (dp[amount] > amount) {

            System.out.println(
                    "Exact refund not possible");

        } else {

            System.out.println(
                    "Minimum coins using DP: "
                            + dp[amount]);
        }
    }
}
