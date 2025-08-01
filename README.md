# Custom Data Structures

This project is a custom implementation of basic data structures in Java **without using `java.util.*`** (except `Iterator`).  
It includes:

- `MyArrayList<T>` – array-based list structure
- `MyLinkedList<T>` – doubly linked list
- `MyStack<T>` – built using `MyArrayList`
- `MyQueue<T>` – built using `MyLinkedList`
- `MyMinHeap<T>` – min-heap implemented using `MyArrayList`

## 📁 Project Structure


## 🚀 How to Run

1. Open project in **IntelliJ IDEA**
2. Open `Main.java`
3. Run the file – it will test all structures:
    - Stack: push and pop
    - Queue: enqueue and dequeue
    - MinHeap: add and poll

## 🧠 Design Decisions

| Structure     | Based On         | Reason                                  |
|---------------|------------------|------------------------------------------|
| MyStack       | MyArrayList      | Fast add/remove at the end (LIFO)        |
| MyQueue       | MyLinkedList     | Fast addLast + removeFirst (FIFO)        |
| MyMinHeap     | MyArrayList      | Uses index-based binary tree structure   |

## ✅ Interface Implemented

All data structures implement `MyList<T>`, which includes:

```java
void add(T item);
void add(int index, T item);
void set(int index, T item);
T get(int index);
void remove(int index);
void addFirst(T item);
void addLast(T item);
T getFirst();
T getLast();
void removeFirst();
void removeLast();
void sort();
int indexOf(Object o);
int lastIndexOf(Object o);
boolean exists(Object o);
Object[] toArray();
void clear();
int size();
Stack pop: 20
Queue dequeue: A
MinHeap poll: 3
Project by Ayanakuanyshbay
Assignment 2 — Data Structures (Java)