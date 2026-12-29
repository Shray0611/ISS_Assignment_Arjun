package corejava.multithreading;

public class BankAccount{
    private int balance = 1000;
    private final Object lock = new Object();

    public synchronized void deposit(int amount) {
        int newBalance = balance + amount; 
        balance = newBalance;
        System.out.println(Thread.currentThread().getName() + " deposited " + amount + " Balance: " + balance);
    }
    
    public void withdraw(int amount){
        String threadName = Thread.currentThread().getName();

        synchronized (lock) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println(threadName + " withdrew " + amount + " Balance: " + balance);
            } else {
                System.out.println(threadName + " failed to withdraw " + amount + " (Insufficient balance)");
            }
        }
    }

    public int getBalance() {
        return balance;
    }
}