
package com.retail;

import java.util.*;

public class Task4StackQueue {

    static class Order {
        int orderId;
        double amount;

        Order(int id, double amount) {
            this.orderId = id;
            this.amount = amount;
        }

        public String toString() {
            return "Order ID: " + orderId +
                   ", Amount: " + amount;
        }
    }

    static class Edit {
        int orderId;
        double oldAmount;

        Edit(int id, double amount) {
            orderId = id;
            oldAmount = amount;
        }
    }

    static class CustomStack {

        ArrayList<Edit> stack = new ArrayList<>();

        void push(Edit edit) {
            stack.add(edit);
        }

        Edit pop() {
            if (stack.isEmpty()) {
                return null;
            }

            return stack.remove(stack.size() - 1);
        }

        boolean isEmpty() {
            return stack.isEmpty();
        }
    }

    static class CustomQueue {

        static class Node {
            int orderId;
            Node next;

            Node(int id) {
                orderId = id;
            }
        }

        Node front, rear;

        void enqueue(int id) {

            Node newNode = new Node(id);

            if (rear == null) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }

        int dequeue() {

            if (front == null) {
                return -1;
            }

            int id = front.orderId;

            front = front.next;

            if (front == null) {
                rear = null;
            }

            return id;
        }

        boolean isEmpty() {
            return front == null;
        }
    }

    public static void main(String[] args) {

        Order order = new Order(1001, 2500);

        System.out.println("CUSTOM STACK - UNDO ORDER EDIT");

        CustomStack customStack = new CustomStack();

        System.out.println("Original Amount: " + order.amount);

        customStack.push(new Edit(order.orderId, order.amount));

        order.amount = 3500;

        System.out.println("After Edit: " + order.amount);

        if (!customStack.isEmpty()) {

            Edit lastEdit = customStack.pop();

            order.amount = lastEdit.oldAmount;
        }

        System.out.println("After Undo: " + order.amount);


        System.out.println("\nCUSTOM QUEUE - DISPATCH LINE");

        CustomQueue customQueue = new CustomQueue();

        customQueue.enqueue(1001);
        customQueue.enqueue(1002);
        customQueue.enqueue(1003);

        while (!customQueue.isEmpty()) {
            System.out.println(
                "Dispatching Order: " + customQueue.dequeue()
            );
        }


        System.out.println("\nBUILT-IN STACK - UNDO ORDER EDIT");

        ArrayDeque<Edit> builtInStack = new ArrayDeque<>();

        order.amount = 2500;

        builtInStack.push(new Edit(order.orderId, order.amount));

        order.amount = 4000;

        System.out.println("After Edit: " + order.amount);

        Edit oldEdit = builtInStack.pop();

        order.amount = oldEdit.oldAmount;

        System.out.println("After Undo: " + order.amount);


        System.out.println("\nBUILT-IN QUEUE - DISPATCH LINE");

        Queue<Integer> builtInQueue = new ArrayDeque<>();

        builtInQueue.offer(1001);
        builtInQueue.offer(1002);
        builtInQueue.offer(1003);

        while (!builtInQueue.isEmpty()) {

            System.out.println(
                "Dispatching Order: " + builtInQueue.poll()
            );
        }
    }
}
