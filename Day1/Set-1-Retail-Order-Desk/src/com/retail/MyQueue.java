
package com.retail;

public class MyQueue<T> {

    private Object[] queue;
    private int front;
    private int rear;
    private int size;

    public MyQueue(int capacity) {

        queue = new Object[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(T value) {

        if (size == queue.length) {
            throw new IllegalStateException("Queue is full");
        }

        rear = (rear + 1) % queue.length;
        queue[rear] = value;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {

        if (isEmpty()) {
            return null;
        }

        T value = (T) queue[front];

        queue[front] = null;
        front = (front + 1) % queue.length;
        size--;

        return value;
    }

    @SuppressWarnings("unchecked")
    public T peek() {

        if (isEmpty()) {
            return null;
        }

        return (T) queue[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
