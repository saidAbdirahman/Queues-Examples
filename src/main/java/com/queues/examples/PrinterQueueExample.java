package com.queues.examples;

import java.util.LinkedList;
import java.util.Queue;

/** Example 1: documents waiting for a printer (Java Queue: add, peek, remove, size). */
public class PrinterQueueExample {
    public static void main(String[] args) {
        Queue<String> printer = new LinkedList<>();
        printer.add("Report.pdf");
        printer.add("Notes.docx");
        printer.add("Photo.png");

        System.out.println("Jobs waiting: " + printer);
        System.out.println("Next to print: " + printer.peek());
        System.out.println("Printing: " + printer.remove());
        System.out.println("Jobs left: " + printer.size());
        System.out.println("Queue now: " + printer);
    }
}
