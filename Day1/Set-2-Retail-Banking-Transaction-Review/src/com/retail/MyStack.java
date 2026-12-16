package com.retail;

public class MyStack<T> {
    private Object[] stack;
    private int top;

    public MyStack(int capacity) {
        stack = new Object[capacity];
        top = -1;
    }

    public void push(T value) {
        if (top == stack.length - 1) {
            throw new IllegalStateException("Stack is full");
        }

        stack[++top] = value;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (top == -1) {
            throw new IllegalStateException("Stack is empty");
        }

        T value = (T) stack[top];
        stack[top--] = null;

        return value;
    }

    public boolean isEmpty() {
        return top == -1;
    }
}