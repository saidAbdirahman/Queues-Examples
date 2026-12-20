package com.queues.array;

import com.queues.exceptions.EmptyQueueException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CircularArrayQueueTest {

    @Test
    void newQueueIsEmpty() {
        CircularArrayQueue<String> q = new CircularArrayQueue<>();
        assertTrue(q.isEmpty());
        assertEquals(0, q.size());
        assertEquals(10, q.capacity());
    }

    @Test
    void dequeueFollowsFifoOrder() {
        CircularArrayQueue<String> q = new CircularArrayQueue<>(5);
        q.enqueue("A");
        q.enqueue("B");
        q.enqueue("C");
        assertEquals("A", q.dequeue());
        assertEquals("B", q.dequeue());
        assertEquals("C", q.first());
    }

    @Test
    void wrapsAroundWithoutExpanding() {
        CircularArrayQueue<String> q = new CircularArrayQueue<>(3);
        q.enqueue("A");
        q.enqueue("B");
        q.enqueue("C");
        q.dequeue();          // frees index 0
        q.enqueue("D");       // reuses index 0
        assertEquals(3, q.capacity());
        assertEquals("[B, C, D]", q.toString());
    }

    @Test
    void expandsWhenFull() {
        CircularArrayQueue<Integer> q = new CircularArrayQueue<>(2);
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        assertEquals(4, q.capacity());
        assertEquals(3, q.size());
        assertEquals("[1, 2, 3]", q.toString());
    }

    @Test
    void expandKeepsOrderAfterWrapAround() {
        CircularArrayQueue<Integer> q = new CircularArrayQueue<>(3);
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.dequeue();          // front moves to index 1
        q.enqueue(4);         // wraps to index 0
        q.enqueue(5);         // full -> expand
        assertEquals(6, q.capacity());
        assertEquals("[2, 3, 4, 5]", q.toString());
        assertEquals(2, q.dequeue());
    }

    @Test
    void dequeueOnEmptyThrows() {
        CircularArrayQueue<Integer> q = new CircularArrayQueue<>(2);
        assertThrows(EmptyQueueException.class, q::dequeue);
    }

    @Test
    void firstOnEmptyThrows() {
        CircularArrayQueue<Integer> q = new CircularArrayQueue<>(2);
        assertThrows(EmptyQueueException.class, q::first);
    }

    @Test
    void invalidCapacityThrows() {
        assertThrows(IllegalArgumentException.class, () -> new CircularArrayQueue<>(0));
    }
}
