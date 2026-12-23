
package com.hospital;

public class Task4QueueStack {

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

        public void enqueue(int patientId) {

            if (size == capacity) {
                System.out.println("Queue is full!");
                return;
            }

            rear = (rear + 1) % capacity;

            queue[rear] = patientId;
            size++;

            System.out.println(
                "Patient " + patientId + " joined the queue."
            );
        }

        public int dequeue() {

            if (isEmpty()) {
                System.out.println("Queue is empty!");
                return -1;
            }

            int patientId = queue[front];

            front = (front + 1) % capacity;
            size--;

            return patientId;
        }

        public int peek() {

            if (isEmpty()) {
                return -1;
            }

            return queue[front];
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public void display() {

            if (isEmpty()) {
                System.out.println("Queue is empty.");
                return;
            }

            System.out.println("Current Walk-in Queue:");

            for (int i = 0; i < size; i++) {

                int index = (front + i) % capacity;

                System.out.println(queue[index]);
            }
        }
    }

    static class CustomStack {

        private int[] stack;
        private int top;
        private int capacity;

        public CustomStack(int capacity) {

            this.capacity = capacity;
            stack = new int[capacity];

            top = -1;
        }

        public void push(int patientId) {

            if (top == capacity - 1) {
                System.out.println("Stack is full!");
                return;
            }

            stack[++top] = patientId;

            System.out.println(
                "Patient " + patientId + " viewed."
            );
        }

        public int pop() {

            if (isEmpty()) {
                System.out.println("Stack is empty!");
                return -1;
            }

            return stack[top--];
        }

        public int peek() {

            if (isEmpty()) {
                return -1;
            }

            return stack[top];
        }

        public boolean isEmpty() {
            return top == -1;
        }

        public void display() {

            if (isEmpty()) {
                System.out.println("No viewing history.");
                return;
            }

            System.out.println(
                "Recently Viewed Patients (Newest First):"
            );

            for (int i = top; i >= 0; i--) {
                System.out.println(stack[i]);
            }
        }
    }


    public static void main(String[] args) {

        CustomQueue walkInQueue = new CustomQueue(5);

        System.out.println("===== WALK-IN QUEUE =====");

        walkInQueue.enqueue(1001);
        walkInQueue.enqueue(1002);
        walkInQueue.enqueue(1003);

        walkInQueue.display();

        System.out.println(
            "\nNext patient: " + walkInQueue.peek()
        );

        System.out.println(
            "Serving patient: " + walkInQueue.dequeue()
        );

        System.out.println(
            "Serving patient: " + walkInQueue.dequeue()
        );

        walkInQueue.enqueue(1004);

        walkInQueue.display();


        CustomStack recentHistory = new CustomStack(5);

        System.out.println("\n===== RECENT PATIENT HISTORY =====");

        recentHistory.push(1001);
        recentHistory.push(1002);
        recentHistory.push(1003);

        recentHistory.display();

        System.out.println(
            "\nMost Recent Patient: " + recentHistory.peek()
        );

        System.out.println(
            "Removing Recent Patient: " + recentHistory.pop()
        );

        recentHistory.display();
    }
}

// Output:

// ===== WALK-IN QUEUE =====
// Patient 1001 joined the queue.
// Patient 1002 joined the queue.
// Patient 1003 joined the queue.
// Current Walk-in Queue:
// 1001
// 1002
// 1003

// Next patient: 1001
// Serving patient: 1001
// Serving patient: 1002
// Patient 1004 joined the queue.
// Current Walk-in Queue:
// 1003
// 1004

// ===== RECENT PATIENT HISTORY =====
// Patient 1001 viewed.
// Patient 1002 viewed.
// Patient 1003 viewed.
// Recently Viewed Patients (Newest First):
// 1003
// 1002
// 1001

// Most Recent Patient: 1003
// Removing Recent Patient: 1003
// Recently Viewed Patients (Newest First):
// 1002
// 1001
