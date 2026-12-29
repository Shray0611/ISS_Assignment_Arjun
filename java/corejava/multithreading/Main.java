package corejava.multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    // volatile ensures visibility of changes across all threads immediately
    private static volatile boolean isRunning = true;

    public static void main(String[] args) throws InterruptedException {
        BankAccount sharedAccount = new BankAccount();

        ExecutorService executor = Executors.newFixedThreadPool(3);

        Thread monitorThread = new Thread(() -> {
            while (isRunning) {
            }
            System.out.println("Monitor noticed isRunning changed to false. Stopping.");
        });
        monitorThread.start();


        executor.submit(new WorkerTask(sharedAccount, true, 500));
        executor.submit(new WorkerTask(sharedAccount, false, 300));
        executor.submit(new WorkerTask(sharedAccount, false, 400));
        executor.submit(new WorkerTask(sharedAccount, true, 200));

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        isRunning = false;
        monitorThread.join();

        System.out.println("Final Balance: " + sharedAccount.getBalance());
    }
}