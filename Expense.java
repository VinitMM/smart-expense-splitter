import java.io.Serializable;
import java.util.List;

/**
 * Represents a single expense in the group.
 */
public class Expense implements Serializable {
    private static final long serialVersionUID = 1L;
    private String description;
    private double amount;
    private User payer;
    private List<User> involvedParticipants;

    public Expense(String description, double amount, User payer, List<User> involvedParticipants) {
        this.description = description;
        this.amount = amount;
        this.payer = payer;
        this.involvedParticipants = involvedParticipants;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public User getPayer() {
        return payer;
    }

    public List<User> getInvolvedParticipants() {
        return involvedParticipants;
    }

    @Override
    public String toString() {
        return String.format("%s paid %.2f for %s", payer.getName(), amount, description);
    }
}
