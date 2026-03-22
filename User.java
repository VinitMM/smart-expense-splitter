import java.io.Serializable;

/**
 * Represents a participant in the expense splitter group.
 */
public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private double balance; // Positive means user is owed, negative means user owes.

    public User(String name) {
        this.name = name;
        this.balance = 0.0;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void updateBalance(double amount) {
        this.balance += amount;
    }

    @Override
    public String toString() {
        return String.format("%s (Balance: %.2f)", name, balance);
    }
}
