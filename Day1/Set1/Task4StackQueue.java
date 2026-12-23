
package com.retail;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;
import java.util.Queue;

public class Task4StackQueue {

    static class CustomStack {

        private ArrayList<Order> stack = new ArrayList<>();

        public void push(Order order) {
            stack.add(order);
        }

        public Order pop() {

            if (stack.isEmpty()) {
                return null;
            }

            return stack.remove(stack.size() - 1);
        }

        public Order peek() {

            if (stack.isEmpty()) {
                return null;
            }

            return stack.get(stack.size() - 1);
        }

        public boolean isEmpty() {
            return stack.isEmpty();
        }

        public int size() {
            return stack.size();
        }
    }

    static class CustomQueue {

        private ArrayList<Order> queue = new ArrayList<>();
        
        public void enqueue(Order order) {
            queue.add(order);
        }

        public Order dequeue() {

            if (queue.isEmpty()) {
                return null;
            }

            return queue.remove(0);
        }

        public Order peek() {

            if (queue.isEmpty()) {
                return null;
            }

            return queue.get(0);
        }

        public boolean isEmpty() {
            return queue.isEmpty();
        }

        public int size() {
            return queue.size();
        }
    }

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("    TASK 4 - STACK AND QUEUE");
        System.out.println("====================================");

        OrderLoader.generateCSV("orders.csv");

        ArrayList<Order> orders =
                OrderLoader.loadOrders("orders.csv");

        if (orders.size() < 3) {
            System.out.println("Insufficient orders.");
            return;
        }

        System.out.println("\n--- CUSTOM STACK ---");

        CustomStack customStack = new CustomStack();

        Order order1 = orders.get(0);
        Order order2 = orders.get(1);
        Order order3 = orders.get(2);

        customStack.push(order1);
        customStack.push(order2);
        customStack.push(order3);

        System.out.println("Orders pushed: "
                + customStack.size());

        System.out.println("Last edited order:");
        System.out.println(customStack.peek());

        Order undoneOrder = customStack.pop();

        System.out.println("\nUndo last order edit:");
        System.out.println(undoneOrder);

        System.out.println("Remaining orders: "
                + customStack.size());

        System.out.println("\n--- CUSTOM QUEUE ---");

        CustomQueue customQueue = new CustomQueue();

        customQueue.enqueue(order1);
        customQueue.enqueue(order2);
        customQueue.enqueue(order3);

        System.out.println("Orders in dispatch line: "
                + customQueue.size());

        System.out.println("Next order for dispatch:");
        System.out.println(customQueue.peek());

        Order dispatchedOrder = customQueue.dequeue();

        System.out.println("\nDispatched order:");
        System.out.println(dispatchedOrder);

        System.out.println("Remaining orders: "
                + customQueue.size());

        System.out.println("\n--- BUILT-IN STACK ---");

        Stack<Order> builtInStack = new Stack<>();

        builtInStack.push(order1);
        builtInStack.push(order2);
        builtInStack.push(order3);

        System.out.println("Stack size: "
                + builtInStack.size());

        System.out.println("Top order:");
        System.out.println(builtInStack.peek());

        System.out.println("Undo operation:");

        System.out.println(builtInStack.pop());

        System.out.println("Remaining orders: "
                + builtInStack.size());

        System.out.println("\n--- BUILT-IN QUEUE ---");

        Queue<Order> builtInQueue = new LinkedList<>();

        builtInQueue.offer(order1);
        builtInQueue.offer(order2);
        builtInQueue.offer(order3);

        System.out.println("Queue size: "
                + builtInQueue.size());

        System.out.println("Next dispatch order:");
        System.out.println(builtInQueue.peek());

        System.out.println("Dispatch operation:");

        System.out.println(builtInQueue.poll());

        System.out.println("Remaining orders: "
                + builtInQueue.size());

        System.out.println("\n--- COMPARISON ---");

        System.out.println("Custom Stack: LIFO");

        System.out.println("Built-in Stack: LIFO");

        System.out.println("Custom Queue: FIFO");

        System.out.println("Built-in Queue: FIFO");

        System.out.println("\n--- COMPLEXITY ---");

        System.out.println("Custom Stack Push: O(1) amortized");

        System.out.println("Custom Stack Pop: O(1)");

        System.out.println("Built-in Stack Push: O(1) amortized");

        System.out.println("Built-in Stack Pop: O(1)");

        System.out.println("Custom ArrayList Queue Enqueue: O(1) amortized");

        System.out.println("Custom ArrayList Queue Dequeue: O(n)");

        System.out.println("Built-in LinkedList Queue Enqueue: O(1)");

        System.out.println("Built-in LinkedList Queue Dequeue: O(1)");
    }
}

// Output:

// ====================================
//     TASK 4 - STACK AND QUEUE
// ====================================
// Existing CSV file found.

// --- CUSTOM STACK ---
// Orders pushed: 3
// Last edited order:
// Order ID: 100003 | Customer ID: 502 | Amount: 120.00 | Created At: 2026-12-20T10:02

// Undo last order edit:
// Order ID: 100003 | Customer ID: 502 | Amount: 120.00 | Created At: 2026-12-20T10:02
// Remaining orders: 2

// --- CUSTOM QUEUE ---
// Orders in dispatch line: 3
// Next order for dispatch:
// Order ID: 100001 | Customer ID: 500 | Amount: 100.00 | Created At: 2026-12-20T10:00

// Dispatched order:
// Order ID: 100001 | Customer ID: 500 | Amount: 100.00 | Created At: 2026-12-20T10:00
// Remaining orders: 2

// --- BUILT-IN STACK ---
// Stack size: 3
// Top order:
// Order ID: 100003 | Customer ID: 502 | Amount: 120.00 | Created At: 2026-12-20T10:02
// Undo operation:
// Order ID: 100003 | Customer ID: 502 | Amount: 120.00 | Created At: 2026-12-20T10:02
// Remaining orders: 2

// --- BUILT-IN QUEUE ---
// Queue size: 3
// Next dispatch order:
// Order ID: 100001 | Customer ID: 500 | Amount: 100.00 | Created At: 2026-12-20T10:00
// Dispatch operation:
// Order ID: 100001 | Customer ID: 500 | Amount: 100.00 | Created At: 2026-12-20T10:00
// Remaining orders: 2

// --- COMPARISON ---
// Custom Stack: LIFO
// Built-in Stack: LIFO
// Custom Queue: FIFO
// Built-in Queue: FIFO

// --- COMPLEXITY ---
// Custom Stack Push: O(1) amortized
// Custom Stack Pop: O(1)
// Built-in Stack Push: O(1) amortized
// Built-in Stack Pop: O(1)
// Custom ArrayList Queue Enqueue: O(1) amortized
// Custom ArrayList Queue Dequeue: O(n)
// Built-in LinkedList Queue Enqueue: O(1)
// Built-in LinkedList Queue Dequeue: O(1)
