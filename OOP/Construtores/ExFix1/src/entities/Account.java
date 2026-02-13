package entities;

public class Account {

    private final int id;
    private String holder;
    private double balance;

    public Account(int id, String holder, double initialDeposit) {
        this.id = id;
        this.holder = holder;
        deposit(initialDeposit);
    }

    public int getId() {
        return id;
    }

    public String getHolder() {
        return holder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount + 5.0;
    }

    public String toString() {
        return "Account " + id + ", Holder: " + holder + ", Balance: $" + String.format("%.2f\n", balance);
    }

}
