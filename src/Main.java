public class Main {
    public static void main(String[] args) {
        // Stack
        MyStack<Integer> stack = new MyStack<>();
        stack.push(10);
        stack.push(20);
        System.out.println("Stack pop: " + stack.pop()); // 20

        // Queue
        MyQueue<String> queue = new MyQueue<>();
        queue.enqueue("A");
        queue.enqueue("B");
        System.out.println("Queue dequeue: " + queue.dequeue()); // A

        // MinHeap
        MyMinHeap<Integer> heap = new MyMinHeap<>();
        heap.add(5);
        heap.add(3);
        heap.add(7);
        System.out.println("MinHeap poll: " + heap.poll()); // 3
    }
}
