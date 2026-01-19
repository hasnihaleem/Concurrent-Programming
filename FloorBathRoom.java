package SharedBathroomStall;

import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

// FloorBathRoom class to define the bathroom simulation
public class FloorBathRoom {
    // Constants for the number of stalls and users
    final int bathroomStalls;
    final int num_employees;

    // Semaphore to control access to bathroom stalls
    private final Semaphore stalls;

    // Constructor to initialize the bathroom
    public FloorBathRoom(int bathroomStalls, int num_employees) {
        this.bathroomStalls = bathroomStalls;
        this.num_employees = num_employees;
        this.stalls = new Semaphore(bathroomStalls, true); // Fair semaphore for equal access
    }

    // Method representing a person using the bathroom
    public void useBathroom(String userName) {
        try {
            System.out.println(userName + " is waiting for a stall...");
            stalls.acquire(); // Acquire a stall

            System.out.println(userName + " is using a stall.");
            // Simulate time taken to use the bathroom
            Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 3000));

            System.out.println(userName + " has left the stall.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            stalls.release(); // Release the stall for others
        }
    }
}
