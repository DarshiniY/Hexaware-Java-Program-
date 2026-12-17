
package com.retail;

import java.util.*;

public class Task2Sorting {

    static class Order {
        int orderId;
        double amount;

        Order(int id, double amount) {
            this.orderId = id;
            this.amount = amount;
        }

        public String toString() {
            return orderId + " : " + amount;
        }
    }

    static Order[] generateOrders(int n) {

        Order[] orders = new Order[n];
        Random random = new Random(10);

        for (int i = 0; i < n; i++) {
            orders[i] = new Order(
                100001 + i,
                100 + random.nextInt(10000)
            );
        }

        return orders;
    }

    static void bubbleSort(Order[] orders) {

        int n = orders.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (orders[j].amount < orders[j + 1].amount) {

                    Order temp = orders[j];
                    orders[j] = orders[j + 1];
                    orders[j + 1] = temp;
                }
            }
        }
    }

    // Merge Sort - Descending Order
    static void mergeSort(Order[] orders, int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            mergeSort(orders, left, mid);
            mergeSort(orders, mid + 1, right);

            merge(orders, left, mid, right);
        }
    }

    static void merge(Order[] orders, int left, int mid, int right) {

        Order[] temp = new Order[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {

            if (orders[i].amount >= orders[j].amount) {
                temp[k++] = orders[i++];
            } else {
                temp[k++] = orders[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = orders[i++];
        }

        while (j <= right) {
            temp[k++] = orders[j++];
        }

        for (int x = 0; x < temp.length; x++) {
            orders[left + x] = temp[x];
        }
    }

    static void display(Order[] orders) {

        for (int i = 0; i < Math.min(10, orders.length); i++) {
            System.out.println(orders[i]);
        }
    }

    static void traceBubbleSort() {

        int[] a = {500, 200, 800, 100, 400};

        System.out.println("\nBubble Sort Passes:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < a.length - i - 1; j++) {

                if (a[j] < a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }

            System.out.println(
                "Pass " + (i + 1) + ": " + Arrays.toString(a)
            );
        }
    }

    static void traceMergeSort() {

        int[] a = {500, 200, 800, 100, 400};

        System.out.println("\nMerge Sort (first three merges):");

        int[] m1 = mergeArrays(
            new int[]{500}, new int[]{200}
        );
        System.out.println("Merge 1: " + Arrays.toString(m1));

        int[] m2 = mergeArrays(
            m1, new int[]{800}
        );
        System.out.println("Merge 2: " + Arrays.toString(m2));

        int[] m3 = mergeArrays(
            new int[]{100}, new int[]{400}
        );
        System.out.println("Merge 3: " + Arrays.toString(m3));
    }

    static int[] mergeArrays(int[] a, int[] b) {

        int[] result = new int[a.length + b.length];

        int i = 0, j = 0, k = 0;

        while (i < a.length && j < b.length) {
            if (a[i] >= b[j]) {
                result[k++] = a[i++];
            } else {
                result[k++] = b[j++];
            }
        }

        while (i < a.length) {
            result[k++] = a[i++];
        }

        while (j < b.length) {
            result[k++] = b[j++];
        }

        return result;
    }

    public static void main(String[] args) {

        traceBubbleSort();
        traceMergeSort();

        int n = 10000;

        Order[] original = generateOrders(n);

        Order[] bubble = original.clone();
        Order[] merge = original.clone();
        Order[] builtin = original.clone();

        System.out.println("\nTotal Orders: " + n);

        long start = System.nanoTime();
        bubbleSort(bubble);
        long end = System.nanoTime();

        System.out.println("\nBubble Sort Time: "
                + (end - start) + " ns");

        start = System.nanoTime();
        mergeSort(merge, 0, merge.length - 1);
        end = System.nanoTime();

        System.out.println("Merge Sort Time: "
                + (end - start) + " ns");

        start = System.nanoTime();

        Arrays.sort(builtin,
            (a, b) -> Double.compare(b.amount, a.amount));

        end = System.nanoTime();

        System.out.println("Built-in Sort Time: "
                + (end - start) + " ns");

        System.out.println("\nBubble Sort Result:");
        display(bubble);

        System.out.println("\nMerge Sort Result:");
        display(merge);

        System.out.println("\nBuilt-in Sort Result:");
        display(builtin);
    }
}
