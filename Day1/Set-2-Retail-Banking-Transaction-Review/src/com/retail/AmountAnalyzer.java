package com.retail;

import java.util.List;

public class AmountAnalyzer {

    public static double[] bruteForce(List<Transaction> transactions) {
        double min = Double.MAX_VALUE;
        double max = -Double.MAX_VALUE;

        for (Transaction t : transactions) {
            min = Math.min(min, t.getAmount());
            max = Math.max(max, t.getAmount());
        }

        return new double[]{min, max};
    }

    public static double[] divideAndConquer(List<Transaction> transactions,
                                            int low, int high) {

        if (low == high) {
            double value = transactions.get(low).getAmount();
            return new double[]{value, value};
        }

        if (high == low + 1) {
            double a = transactions.get(low).getAmount();
            double b = transactions.get(high).getAmount();

            return new double[]{Math.min(a, b), Math.max(a, b)};
        }

        int mid = low + (high - low) / 2;

        double[] left = divideAndConquer(transactions, low, mid);
        double[] right = divideAndConquer(transactions, mid + 1, high);

        return new double[]{
                Math.min(left[0], right[0]),
                Math.max(left[1], right[1])
        };
    }
}