package com.queues.javaapi;

import org.junit.jupiter.api.Test;

import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

import static org.junit.jupiter.api.Assertions.*;

/** Checks the Java Queue behaviour the chapter describes (slides 16–21). */
class JavaQueueApiTest {

    @Test
    void removesInFifoOrder() {
        Queue<Integer> q = new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        assertEquals(10, q.remove());
    }

    @Test
    void peekLooksWithoutRemoving() {
        Queue<String> q = new LinkedList<>();
        q.offer("Ali");
        assertEquals("Ali", q.peek());
        assertEquals(1, q.size());
    }

    @Test
    void pollAndPeekReturnNullWhenEmpty() {
        Queue<String> q = new LinkedList<>();
        assertNull(q.poll());
        assertNull(q.peek());
    }

    @Test
    void removeAndElementThrowWhenEmpty() {
        Queue<String> q = new LinkedList<>();
        assertThrows(NoSuchElementException.class, q::remove);
        assertThrows(NoSuchElementException.class, q::element);
    }
}
