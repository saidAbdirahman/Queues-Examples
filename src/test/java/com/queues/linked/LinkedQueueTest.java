package com.queues.linked;

import com.queues.exceptions.EmptyQueueException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LinkedQueueTest {
    private LinkedQueue<Integer> q;

    @BeforeEach
    void setUp() {
        q = new LinkedQueue<>();
    }

    @Test
    void newQueueIsEmpty() {
        assertTrue(q.isEmpty());
        assertEquals(0, q.size());
        assertEquals("[]", q.toString());
    }

    @Test
    void dequeueFollowsFifoOrder() {
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        assertEquals(10, q.dequeue());
        assertEquals(20, q.dequeue());
        assertEquals(30, q.dequeue());
        assertTrue(q.isEmpty());
    }

    @Test
    void firstDoesNotRemove() {
        q.enqueue(5);
        q.enqueue(6);
        assertEquals(5, q.first());
        assertEquals(2, q.size());
    }

    @Test
    void sizeTracksEnqueueAndDequeue() {
        q.enqueue(1);
        q.enqueue(2);
        q.dequeue();
        q.enqueue(3);
        assertEquals(2, q.size());
        assertEquals("[2, 3]", q.toString());
    }

    @Test
    void canReuseQueueAfterEmptying() {
        q.enqueue(1);
        q.dequeue();
        q.enqueue(2);
        assertEquals(2, q.first());
        assertEquals("[2]", q.toString());
    }

    @Test
    void dequeueOnEmptyThrows() {
        assertThrows(EmptyQueueException.class, () -> q.dequeue());
    }

    @Test
    void firstOnEmptyThrows() {
        assertThrows(EmptyQueueException.class, () -> q.first());
    }
}
