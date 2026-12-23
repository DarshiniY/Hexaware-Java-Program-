
package com.banking;

public class Task4ReviewQueueStack {

    static class CustomQueue {

        private int[] queue;
        private int front;
        private int rear;
        private int size;
        private int capacity;

        public CustomQueue(int capacity) {

            this.capacity = capacity;
            queue = new int[capacity];

            front = 0;
            rear = -1;
            size = 0;
        }

        public void enqueue(int transactionId) {

            if (size == capacity) {
                System.out.println("Queue is full!");
                return;
            }

            rear = (rear + 1) % capacity;

            queue[rear] = transactionId;

            size++;

            System.out.println(
                    "Added to review queue: " + transactionId
            );
        }

        public int dequeue() {

            if (size == 0) {
                System.out.println("Queue is empty!");
                return -1;
            }

            int transactionId = queue[front];

            front = (front + 1) % capacity;

            size--;

            return transactionId;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public void display() {

            System.out.println("Current Review Queue:");

            for (int i = 0; i < size; i++) {

                int index = (front + i) % capacity;

                System.out.println(queue[index]);
            }
        }
    }

    static class CustomStack {

        private double[] stack;
        private int top;
        private int capacity;

        public CustomStack(int capacity) {

            this.capacity = capacity;

            stack = new double[capacity];

            top = -1;
        }

        public void push(double amount) {

            if (top == capacity - 1) {
                System.out.println("Stack is full!");
                return;
            }

            stack[++top] = amount;

            System.out.println(
                    "Adjustment recorded: Rs. " + amount
            );
        }

        public double pop() {

            if (top == -1) {
                System.out.println("No adjustment to reverse!");
                return -1;
            }

            return stack[top--];
        }

        public boolean isEmpty() {
            return top == -1;
        }

        public void display() {

            System.out.println("Adjustment History:");

            for (int i = top; i >= 0; i--) {

                System.out.println("Rs. " + stack[i]);
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("===== MANUAL REVIEW QUEUE =====");

        CustomQueue reviewQueue = new CustomQueue(5);

        reviewQueue.enqueue(100101);
        reviewQueue.enqueue(100102);
        reviewQueue.enqueue(100103);

        reviewQueue.display();

        System.out.println("\nProcessing Reviews:");

        System.out.println(
                "Reviewed Transaction: " + reviewQueue.dequeue()
        );

        System.out.println(
                "Reviewed Transaction: " + reviewQueue.dequeue()
        );

        reviewQueue.display();

        System.out.println("\n===== REVERSE LAST ADJUSTMENT =====");

        CustomStack adjustmentStack = new CustomStack(5);

        adjustmentStack.push(500);
        adjustmentStack.push(1000);
        adjustmentStack.push(250);

        adjustmentStack.display();

        System.out.println("\nReversing Last Adjustment:");

        double reversedAmount = adjustmentStack.pop();

        System.out.println(
                "Reversed Adjustment: Rs. " + reversedAmount
        );

        adjustmentStack.display();



        System.out.println("\n===== EMPTY CONDITION TEST =====");

        while (!reviewQueue.isEmpty()) {
            System.out.println(
                    "Reviewed Transaction: " + reviewQueue.dequeue()
            );
        }

        System.out.println(
                "Queue Empty: " + reviewQueue.isEmpty()
        );

        while (!adjustmentStack.isEmpty()) {
            System.out.println(
                    "Reversed Adjustment: Rs. "
                    + adjustmentStack.pop()
            );
        }

        System.out.println(
                "Stack Empty: " + adjustmentStack.isEmpty()
        );
    }
}

// Output:

// ===== MANUAL REVIEW QUEUE =====
// Added to review queue: 100101
// Added to review queue: 100102
// Added to review queue: 100103
// Current Review Queue:
// 100101
// 100102
// 100103

// Processing Reviews:
// Reviewed Transaction: 100101
// Reviewed Transaction: 100102
// Current Review Queue:
// 100103

// ===== REVERSE LAST ADJUSTMENT =====
// Adjustment recorded: Rs. 500.0
// Adjustment recorded: Rs. 1000.0
// Adjustment recorded: Rs. 250.0
// Adjustment History:
// Rs. 250.0
// Rs. 1000.0
// Rs. 500.0

// Reversing Last Adjustment:
// Reversed Adjustment: Rs. 250.0
// Adjustment History:
// Rs. 1000.0
// Rs. 500.0

// ===== EMPTY CONDITION TEST =====
// Reviewed Transaction: 100103
// Queue Empty: true
// Reversed Adjustment: Rs. 1000.0
// Reversed Adjustment: Rs. 500.0
// Stack Empty: true
