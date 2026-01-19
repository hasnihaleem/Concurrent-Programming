package CoffeeShopOrderingSystem;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// Monitor/Shared Resource
public class CoffeeShop {
    private final int capacity; // Maximum number of orders the queue can hold
    private final Queue<String> queue = new LinkedList<>(); // Initialized a new LinkedList
    private boolean open = true; // Coffee shop status: open/closed

    private final Lock lock = new ReentrantLock(); // Created a new Reentrant Lock for Concurrency
    private final Condition full = lock.newCondition();   // Condition for full queue
    private final Condition empty = lock.newCondition();  // Condition for empty queue

    // Parameterized Constructor to set the initial Capacity
    public CoffeeShop(int capacity) {
        this.capacity = capacity;
    }

    // Method for customers to place an order - Re-entrant Lock for Synchronization
    public void placeOrder(String order) throws InterruptedException {
        lock.lock();
        try {
            while (queue.size() >= capacity) {
                System.out.println(Thread.currentThread().getName() + " is waiting. Queue is full.");
                full.await(); // Wait until space is available
            }
            queue.add(order);
            System.out.println(Thread.currentThread().getName() + " placed order: " + order);
            empty.signalAll(); // Notify baristas to prepare orders
        } finally {
            lock.unlock();
        }
    }

    // Method for baristas to prepare an order - Re-entrant Lock for Synchronization
    public String prepareOrder() throws InterruptedException {
        lock.lock();
        try {
            while (queue.isEmpty()) {
                if (!open) return null; // Exit condition if shop is closed and queue is empty
                System.out.println(Thread.currentThread().getName() + " is waiting. Queue is empty.");
                empty.await(); // Wait until an order is available
            }
            String order = queue.poll();
            System.out.println(Thread.currentThread().getName() + " prepared order: " + order);
            full.signalAll(); // Notify customers that space is available
            return order;
        } finally {
            lock.unlock();
        }
    }

    // Method to close the coffee shop
    public void closeShop() {
        lock.lock();
        try {
            open = false;
            empty.signalAll(); // Wake up all waiting baristas to exit
        } finally {
            lock.unlock();
        }
    }
}
