package com.queues.examples;

import com.queues.linked.LinkedQueue;

/** Example 5: our own LinkedQueue (enqueue, dequeue, first, size, printQueue). */
public class LinkedQueueExample {
    public static void main(String[] args) {
        LinkedQueue<Integer> q = new LinkedQueue<>();
        q.enqueue(5);
        q.enqueue(10);
        q.enqueue(15);
        q.printQueue();

        System.out.println("Removed: " + q.dequeue());
        q.printQueue();

        System.out.println("First: " + q.first());
        System.out.println("Size: " + q.size());
    }
}
