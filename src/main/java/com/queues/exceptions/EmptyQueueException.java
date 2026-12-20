package com.queues.exceptions;

/** Thrown when dequeue() or first() is called on an empty queue. */
public class EmptyQueueException extends RuntimeException {
    public EmptyQueueException() {
        super("Queue is empty");
    }
}
