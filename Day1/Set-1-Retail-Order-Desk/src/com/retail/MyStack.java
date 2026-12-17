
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

        if (isEmpty()) {
            return null;
        }

        T value = (T) stack[top];

        stack[top] = null;
        top--;

        return value;
    }

    @SuppressWarnings("unchecked")
    public T peek() {

        if (isEmpty()) {
            return null;
        }

        return (T) stack[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }
}
