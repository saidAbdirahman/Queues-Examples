package com.queues.adt;

/**
 * The Queue ADT (slide 24): the classic operations every queue provides.
 */
public interface QueueADT<T> {
    void enqueue(T element);   // add to the rear
    T dequeue();               // remove from the front
    T first();                 // look at the front without removing
    boolean isEmpty();
    int size();
    String toString();
}
