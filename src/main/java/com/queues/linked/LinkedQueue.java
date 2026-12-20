package com.queues.linked;

import com.queues.adt.QueueADT;
import com.queues.exceptions.EmptyQueueException;

/** A queue built from linked nodes, with head (front) and tail (rear) references. */
public class LinkedQueue<T> implements QueueADT<T> {
    private Node<T> head;
    private Node<T> tail;
    private int counter;

    public LinkedQueue() {
        head = tail = null;
        counter = 0;
    }

    @Override
    public void enqueue(T element) {
        Node<T> node = new Node<>(element);
        if (isEmpty())
            head = node;
        else
            tail.setNext(node);
        tail = node;
        counter++;
    }

    @Override
    public T dequeue() {
        if (isEmpty())
            throw new EmptyQueueException();
        T result = head.getElement();
        head = head.getNext();
        counter--;
        if (isEmpty())
            tail = null;
        return result;
    }

    @Override
    public T first() {
        if (isEmpty())
            throw new EmptyQueueException();
        return head.getElement();
    }

    @Override
    public boolean isEmpty() { return counter == 0; }

    @Override
    public int size() { return counter; }

    /** Prints the elements from front to rear. */
    public void printQueue() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.getElement());
            if (current.getNext() != null) sb.append(", ");
            current = current.getNext();
        }
        return sb.append("]").toString();
    }
}
