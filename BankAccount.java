package BankingTransactionSystem;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReadWriteLock;
@SuppressWarnings("All")
class BankAccount {
    // Declared Instance Variables
    private final int id;
    private double balance;
    private final ReadWriteLock lock;

    public BankAccount(int id, double initialBalance) {
        this.id = id;
        this.balance = initialBalance;
        // Fair lock ensures first-come-first-served
        this.lock = new ReentrantReadWriteLock(true);
    }

    // Getter for the ID
    public int getId() {
        return id;
    }

    // Concurrent reads are allowed for balance
    public double getBalance() {
        lock.readLock().lock();
        try {
            return balance; // Safely read the balance
        } finally {
            lock.readLock().unlock();
        }
    }

    // Deposit requires exclusive write lock
    public void deposit(double amount) {
        lock.writeLock().lock();
        try {
            balance += amount;
            System.out.println("Deposited $" + amount + " into Account " + id + ". New Balance: $" + balance);
        } finally {
            lock.writeLock().unlock();
        }
    }

    // Withdraw requires exclusive write lock
    public void withdraw(double amount) {
        lock.writeLock().lock();
        try {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Withdrew $" + amount + " from Account " + id + ". New Balance: $" + balance);
            } else {
                System.out.println("Insufficient funds in Account " + id);
            }
        } finally {
            lock.writeLock().unlock();
        }
    }

    // A sample read-only operation: transaction history
    public void getTransactionHistory() {
        lock.readLock().lock();
        try {
            // Simulate reading transaction history
            System.out.println("Reading transaction history for Account " + id);
        } finally {
            lock.readLock().unlock();
        }
    }

    // Explicit locking for complex multi-account operations (used in transfer logic)
    public void lock() {
        lock.writeLock().lock();
    }

    public void unlock() {
        lock.writeLock().unlock();
    }
}