package com.queues.examples;

import com.queues.array.CircularArrayQueue;

/** Example 7: expandCapacity() doubles the array when it is full. */
public class ExpandCapacityExample {
    public static void main(String[] args) {
        CircularArrayQueue<Integer> q = new CircularArrayQueue<>(2);
        q.enqueue(1);
        q.enqueue(2);        // full (capacity 2)
        q.enqueue(3);        // expandCapacity() -> capacity 4
        q.enqueue(4);
        q.printQueue();
        System.out.println("Size: " + q.size() + ", Capacity: " + q.capacity());
    }
}
