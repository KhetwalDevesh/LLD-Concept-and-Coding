package MultithreadingInJava.Semaphores;

import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class BoundedBlockingQueue {
    // Semaphore to track the number of items in the queue (full spots)
    private Semaphore full;
    // Semaphore to track the number of available empty spots in the queue
    private Semaphore empty;
    // A concurrent dequeue to store the elements of the queue
    private ConcurrentLinkedDeque<Integer> deque;

    // Constructor to initialize the semaphores and the deque
    public BoundedBlockingQueue(int capacity){
        // full starts with 0 since the queue is empty initially
        full = new Semaphore(0);
        // empty start with capacity of the queue
        empty = new Semaphore(capacity);
        // Initialize the concurrent deque to hold the queue elements
        deque = new ConcurrentLinkedDeque<>();
    }

    // Method to add an element to the queue
    public void enqueue(int element) throws InterruptedException {
        // Acquire an empty spot before adding an element
        empty.acquire();

        // Add the element to the front of the dequeue
        deque.addFirst(element);

        // Release a full spot after adding the element
        full.release();
    }

    // Method to remove and retrieve an element from the queue
    public int dequeue() throws InterruptedException {
        int result = -1;

        // Acquire a full spot  before removing an element
        full.acquire();

        // Remove the element from the end of the deque
        result = deque.pollLast();

        // Release an empty spot after removing the element
        empty.release();
        return result;
    }

    // Method to get the current size of the queue
    public int size() throws InterruptedException {
        int result = 0;
        // Retrieve and return the size of the queue
        result = deque.size();
        return result;
    }

    public static void main(String args[]) throws InterruptedException{
        // Create a BoundedBlockingQueue with a capacity of 5
        BoundedBlockingQueue queue = new BoundedBlockingQueue(5);
        // Create a thread pool for testing
        ExecutorService executor = Executors.newFixedThreadPool(10);
        // Producer threads to enqueue elements
        for(int i=1;i<=10;i++){
            final int element = i;
            executor.submit(() -> {
                try {
                    queue.enqueue(element);
                    System.out.println(Thread.currentThread().getName() + " enqueued: " + element);
                } catch (InterruptedException e) {
                    // TODO: handle exception
                    Thread.currentThread().interrupt();
                }
            });
        }

        // Delay to allow some enqueues before starting dequeues
        Thread.sleep(500);

        // Consumer threads to dequeue elements
        for(int i=1;i<=10;i++){
            executor.submit(() -> {
                try {
                    int dequeued = queue.dequeue();
                    System.out.println(Thread.currentThread().getName() + " dequeued: " + dequeued);
                } catch (InterruptedException e) {
                    // TODO: handle exception
                    Thread.currentThread().interrupt();
                }
            });
        }

        Thread.sleep(2000);

        System.out.println("Final queue size: " + queue.size());

        // Shutdown the executor service
        executor.shutdown();

    }
}
