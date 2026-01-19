package BankingTransactionSystem;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

class TransactionSystem {
    private final Map<Integer, BankAccount> accounts;

    // Constructor: Initialize the system with a list of BankAccounts
    public TransactionSystem(List<BankAccount> accountList) {
        accounts = new HashMap<>();
        for (BankAccount account : accountList) {
            accounts.put(account.getId(), account);
        }
    }

    // Safely transfer money between two accounts
    public void transfer(int fromAccountId, int toAccountId, double amount) {
        // Ensure valid accounts
        if (!accounts.containsKey(fromAccountId) || !accounts.containsKey(toAccountId)) {
            System.out.println("Invalid account IDs.");
        }

        BankAccount fromAccount = accounts.get(fromAccountId);
        BankAccount toAccount = accounts.get(toAccountId);

        // Lock accounts in a consistent order to prevent deadlocks
        BankAccount firstLock = fromAccountId < toAccountId ? fromAccount : toAccount;
        BankAccount secondLock = fromAccountId < toAccountId ? toAccount : fromAccount;

        firstLock.lock();
        secondLock.lock();
        try {
            // Check if the sender has sufficient balance
            if (fromAccount.getBalance() < amount) {
                System.out.println("Insufficient funds in Account " + fromAccountId);
                return;
            }

            // Perform the transfer
            fromAccount.withdraw(amount);
            toAccount.deposit(amount);
            System.out.println("Transferred $" + amount + " from Account "
                    + fromAccountId + " to Account " + toAccountId);

        } finally {
            // Unlock in reverse order
            secondLock.unlock();
            firstLock.unlock();
        }
    }

    // Safely reverse a transaction in case of an error
    public void reverseTransaction(int fromAccountId, int toAccountId, double amount) {
        System.out.println("Reversing transaction...");
        transfer(toAccountId, fromAccountId, amount);
    }

    // Print current account balances
    public void printAccountBalances() {
        System.out.println("=== Account Balances ===");
        for (BankAccount account : accounts.values()) {
            System.out.println("Account " + account.getId() + ": $" + account.getBalance());
        }
    }
}