# Queues Examples

Simple Java examples for **Chapter 4: Queues** (Data Structures in Java).
A queue follows **FIFO**: first in, first out. Elements join at the **rear** and leave from the **front**.

## Project structure

```
src/main/java/com/queues/
├── adt/QueueADT.java                 # Queue interface (enqueue, dequeue, first, isEmpty, size)
├── exceptions/EmptyQueueException.java
├── linked/
│   ├── Node.java
│   └── LinkedQueue.java              # queue using linked nodes (head + tail)
├── array/
│   └── CircularArrayQueue.java       # circular array queue with expandCapacity()
└── examples/                         # runnable examples (each has a main method)

src/test/java/com/queues/             # JUnit 5 tests
```

## Examples

| # | Class | What it shows |
|---|-------|---------------|
| 1 | `PrinterQueueExample` | Java `Queue`: `add`, `peek`, `remove`, `size` |
| 2 | `WhatsAppMessagesExample` | `offer` and a `poll()` loop |
| 3 | `NumberQueueExample` | FIFO order with numbers |
| 4 | `ClinicQueueExample` | Empty queue safety: `isEmpty`, `peek`/`poll` return `null` |
| 5 | `LinkedQueueExample` | Our own `LinkedQueue` |
| 6 | `CircularQueueExample` | Circular array wrap-around |
| 7 | `ExpandCapacityExample` | `expandCapacity()` doubles the array when full |

## Java Queue methods

| Job | Throws exception | Returns special value |
|-----|------------------|-----------------------|
| Add at rear | `add()` | `offer()` → `false` |
| Take from front | `remove()` | `poll()` → `null` |
| Look at front | `element()` | `peek()` → `null` |

## Time complexity

| Operation | Circular Array Queue | Linked Queue |
|-----------|---------------------|--------------|
| enqueue | O(1)* | O(1) |
| dequeue, first, isEmpty, size | O(1) | O(1) |
| printQueue | O(n) | O(n) |

\* O(n) on the rare enqueue that calls `expandCapacity()`.

## How to run

Requires **Java 17+** and **Maven**.

```bash
# run all tests
mvn test

# run one example
mvn compile
java -cp target/classes com.queues.examples.LinkedQueueExample
```

In IntelliJ: open the folder as a Maven project, then right-click any example → **Run**.
