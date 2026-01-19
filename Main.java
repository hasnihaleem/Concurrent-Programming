package CoffeeShopOrderingSystem;

public class Main {
    public static void main(String[] args) {
        final int QUEUE_CAPACITY = 3; // Queue size
        final int NUM_CUSTOMERS = 5;  // Number of customers
        final int NUM_BARISTAS = 2;   // Number of baristas

        CoffeeShop coffeeShop = new CoffeeShop(QUEUE_CAPACITY);
        Thread[] threads = new Thread[NUM_CUSTOMERS + NUM_BARISTAS];

        // Create and start customer threads
        for (int i = 0; i < NUM_CUSTOMERS; i++) {
            threads[i] = new Thread(new Customer(coffeeShop, "Coffee-" + (i + 1)), "Customer-" + (i + 1));
        }

        // Create and start barista threads
        for (int i = 0; i < NUM_BARISTAS; i++) {
            threads[NUM_CUSTOMERS + i] = new Thread(new Barista(coffeeShop), "Barista-" + (i + 1));
        }

        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }

        // Wait for all customers to finish placing orders
        for (int i = 0; i < NUM_CUSTOMERS; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // Close the coffee shop after customers are done
        coffeeShop.closeShop();

        // Wait for all baristas to finish processing
        for (int i = NUM_CUSTOMERS; i < threads.length; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Coffee shop simulation completed.");
    }
}