package com.queues.examples;

import java.util.LinkedList;
import java.util.Queue;

/** Example 4: empty-queue safety (isEmpty check, peek and poll return null). */
public class ClinicQueueExample {
    public static void main(String[] args) {
        Queue<String> patients = new LinkedList<>();
        patients.add("Farah");
        patients.add("Sahra");

        for (int i = 1; i <= 3; i++) {
            if (!patients.isEmpty()) {
                System.out.println("Doctor sees: " + patients.remove());
            } else {
                System.out.println("No patients waiting.");
            }
        }

        System.out.println("peek(): " + patients.peek());
        System.out.println("poll(): " + patients.poll());
    }
}
