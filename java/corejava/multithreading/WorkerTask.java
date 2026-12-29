package corejava.multithreading;

public class WorkerTask implements Runnable {
    private final BankAccount account;
    private final boolean isDeposit;
    private final int amount;

    public WorkerTask(BankAccount account, boolean isDeposit, int amount) {
        this.account = account;
        this.isDeposit = isDeposit;
        this.amount = amount;
    }

    @Override
    public void run() {
        if (isDeposit) {
            account.deposit(amount);
        } else {
            account.withdraw(amount);
        }
    }
}