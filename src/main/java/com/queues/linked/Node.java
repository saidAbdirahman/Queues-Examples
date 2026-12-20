package com.queues.linked;

/** One node of a linked queue: an element and a link to the next node. */
public class Node<T> {
    private T element;
    private Node<T> next;

    public Node(T element) {
        this.element = element;
        this.next = null;
    }

    public T getElement() { return element; }
    public void setElement(T element) { this.element = element; }
    public Node<T> getNext() { return next; }
    public void setNext(Node<T> next) { this.next = next; }
}
