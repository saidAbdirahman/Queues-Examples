package com.queues.array;

import com.queues.adt.QueueADT;
import com.queues.exceptions.EmptyQueueException;

/**
 * A queue stored in a circular array. front and rear wrap back to 0
 * using (index + 1) % queue.length, so elements never need shifting.
 * When the array is full, expandCapacity() doubles its size.
 */
public class CircularArrayQueue<T> implements QueueADT<T> {
    private static final int DEFAULT_CAPACITY = 10;
    private int front, rear, count;
    private T[] queue;

    @SuppressWarnings("unchecked")
    public CircularArrayQueue(int initialCapacity) {
        if (initialCapacity <= 0)
            throw new IllegalArgumentException("Capacity must be positive");
        front = rear = count = 0;
        queue = (T[]) new Object[initialCapacity];
    }

    public CircularArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    @Override
    public void enqueue(T element) {
        if (size() == queue.length)
            expandCapacity();
        queue[rear] = element;
        rear = (rear + 1) % queue.length;
        count++;
    }

    @Override
    public T dequeue() {
        if (isEmpty())
            throw new EmptyQueueException();
        T result = queue[front];
        queue[front] = null;
        front = (front + 1) % queue.length;
        count--;
        return result;
    }

    @Override
    public T first() {
        if (isEmpty())
            throw new EmptyQueueException();
        return queue[front];
    }

    @Override
    public boolean isEmpty() { return count == 0; }

    @Override
    public int size() { return count; }

    /** Length of the underlying array. */
    public int capacity() { return queue.length; }

    /** Doubles the array and copies the elements in queue order, starting at index 0. */
    @SuppressWarnings("unchecked")
    private void expandCapacity() {
        T[] larger = (T[]) new Object[queue.length * 2];
        for (int scan = 0; scan < count; scan++) {
            larger[scan] = queue[front];
            front = (front + 1) % queue.length;
        }
        front = 0;
        rear = count;
        queue = larger;
    }

    /** Prints the elements from front to rear. */
    public void printQueue() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        int index = front;
        for (int i = 0; i < count; i++) {
            sb.append(queue[index]);
            if (i < count - 1) sb.append(", ");
            index = (index + 1) % queue.length;
        }
        return sb.append("]").toString();
    }
}
