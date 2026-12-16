package com.retail;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Queue;
import java.util.Random;

public class Main {

    static class Edit {

        Order order;
        double oldAmount;

        Edit(Order order, double oldAmount) {
            this.order = order;
            this.oldAmount = oldAmount;
        }
    }

    public static List<Order> generateOrders(int count) {

        List<Order> orders = new ArrayList<>();

        Random random = new Random(10);

        for (int i = 1; i <= count; i++) {

            orders.add(new Order(
                    i,
                    random.nextInt(1000) + 1,
                    random.nextInt(10000) + 100,
                    LocalDateTime.of(2026, 12, 16, 10, 0)
                            .plusSeconds(i)
            ));
        }

        return orders;
    }

    public static void main(String[] args) {

        try {

            System.out.println("===== RETAIL ORDER DESK =====");

            List<Order> orders =
                    OrderManager.loadOrders("orders.csv");

            System.out.println(
                    "Orders loaded: " + orders.size());

            System.out.println("\n===== TASK 1: SEARCHING =====");

            List<Order> searchData = orders;

            if (orders.size() < 50000) {
                searchData = generateOrders(50000);
                System.out.println(
                        "Generated 50000 records for benchmark.");
            }

            int targetId = searchData.get(
                    searchData.size() - 1).getOrderId();

            long start = System.nanoTime();

            for (int i = 0; i < 1000; i++) {
                OrderManager.linearSearch(searchData, targetId);
            }

            long linearTime = System.nanoTime() - start;

            List<Order> sortedById =
                    new ArrayList<>(searchData);

            sortedById.sort(
                    Comparator.comparingInt(Order::getOrderId));

            start = System.nanoTime();

            for (int i = 0; i < 1000; i++) {
                OrderManager.binarySearch(sortedById, targetId);
            }

            long binaryTime = System.nanoTime() - start;

            System.out.println("Search Order ID: " + targetId);

            System.out.println(
                    "Linear Search: "
                            + linearTime / 1000 + " ns per search");

            System.out.println(
                    "Binary Search: "
                            + binaryTime / 1000 + " ns per search");

            System.out.println(
                    "Linear Search Result: "
                            + OrderManager.linearSearch(
                                    orders, orders.get(0).getOrderId()));

            System.out.println(
                    "Binary Search Result: "
                            + OrderManager.binarySearch(
                                    sortedById, targetId));

            System.out.println("\n===== TASK 2: SORTING =====");

            List<Order> sortData;

            if (orders.size() >= 10000) {
                sortData = new ArrayList<>(
                        orders.subList(0, 10000));
            } else {
                sortData = generateOrders(10000);
            }

            List<Order> bubbleList =
                    new ArrayList<>(sortData);

            long startBubble = System.nanoTime();

            OrderManager.bubbleSort(bubbleList, true);

            long endBubble = System.nanoTime();

            List<Order> mergeList =
                    new ArrayList<>(sortData);

            long startMerge = System.nanoTime();

            OrderManager.mergeSort(mergeList, true);

            long endMerge = System.nanoTime();

            List<Order> builtInList =
                    new ArrayList<>(sortData);

            long startBuiltIn = System.nanoTime();

            OrderManager.builtInSort(builtInList);

            long endBuiltIn = System.nanoTime();

            System.out.println(
                    "\nSorting Benchmark (10000 records)");

            System.out.println(
                    "Bubble Sort: "
                            + (endBubble - startBubble) / 1_000_000
                            + " ms");

            System.out.println(
                    "Merge Sort: "
                            + (endMerge - startMerge) / 1_000_000
                            + " ms");

            System.out.println(
                    "Built-in Sort: "
                            + (endBuiltIn - startBuiltIn) / 1_000_000
                            + " ms");

            System.out.println("\nTop 5 Orders by Amount:");

            for (int i = 0; i < 5; i++) {
                System.out.println(builtInList.get(i));
            }

            System.out.println("\n===== TASK 3: DUPLICATES =====");

            OrderManager.detectDuplicates(orders);

            System.out.println("\n===== TASK 4: STACK =====");

            Order firstOrder = orders.get(0);

            MyStack<Edit> myStack = new MyStack<>(100);

            double oldAmount = firstOrder.getAmount();

            myStack.push(new Edit(firstOrder, oldAmount));

            firstOrder.setAmount(7000);

            System.out.println(
                    "Updated Amount: " + firstOrder.getAmount());

            Edit previousEdit = myStack.pop();

            if (previousEdit != null) {
                previousEdit.order.setAmount(
                        previousEdit.oldAmount);
            }

            System.out.println(
                    "After Undo: " + firstOrder.getAmount());

            ArrayDeque<Edit> builtInStack =
                    new ArrayDeque<>();

            builtInStack.push(
                    new Edit(firstOrder, firstOrder.getAmount()));

            System.out.println(
                    "Built-in Stack Peek: "
                            + builtInStack.peek().oldAmount);

            System.out.println("\n===== TASK 4: QUEUE =====");

            MyQueue<Integer> myQueue = new MyQueue<>(10);

            myQueue.enqueue(101);
            myQueue.enqueue(102);
            myQueue.enqueue(103);

            System.out.println(
                    "Custom Queue First Order: "
                            + myQueue.dequeue());

            Queue<Integer> builtInQueue =
                    new ArrayDeque<>();

            builtInQueue.offer(101);
            builtInQueue.offer(102);
            builtInQueue.offer(103);

            System.out.println(
                    "Built-in Queue First Order: "
                            + builtInQueue.poll());

            System.out.println("\n===== TASK 5: REFUND =====");

            int amount = 6;

            int[] denominations = {1, 3, 4};

            System.out.println("Refund Amount: " + amount);

            RefundCalculator.greedyRefund(
                    amount, denominations);

            RefundCalculator.dpRefund(
                    amount, denominations);

            System.out.println(
                    "\n===== ALL TASKS COMPLETED =====");

        } catch (IOException e) {

            System.out.println(
                    "Error loading CSV: " + e.getMessage());

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage());
        }
    }
}
