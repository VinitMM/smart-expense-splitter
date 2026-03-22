import java.io.*;
import java.util.*;

/**
 * Manages users, expenses, and transaction logic.
 */
public class ExpenseManager implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<User> users;
    private List<Expense> expenses;
    private Map<String, User> userMap;

    public ExpenseManager() {
        this.users = new ArrayList<>();
        this.expenses = new ArrayList<>();
        this.userMap = new HashMap<>();
    }

    public void addUser(String name) {
        if (userMap.containsKey(name)) {
            System.out.println("User already exists.");
            return;
        }
        User newUser = new User(name);
        users.add(newUser);
        userMap.put(name, newUser);
    }

    public List<User> getUsers() {
        return users;
    }

    public User getUser(String name) {
        return userMap.get(name);
    }

    public void addExpense(String description, double amount, String payerName, List<String> involvedUserNames) {
        User payer = userMap.get(payerName);
        if (payer == null) {
            System.out.println("Payer not found.");
            return;
        }

        List<User> involvedUsers = new ArrayList<>();
        for (String name : involvedUserNames) {
            User user = userMap.get(name);
            if (user != null) {
                involvedUsers.add(user);
            }
        }

        if (involvedUsers.isEmpty()) {
            System.out.println("No valid participants involved.");
            return;
        }

        Expense expense = new Expense(description, amount, payer, involvedUsers);
        expenses.add(expense);

        // Split logic: Equal split
        double share = amount / involvedUsers.size();
        payer.updateBalance(amount); // Payer is owed the total amount initially

        for (User user : involvedUsers) {
            user.updateBalance(-share); // Everyone involved (including payer) owes their share
        }
    }

    public void showBalances() {
        System.out.println("\n--- Total Balances ---");
        for (User user : users) {
            System.out.println(user);
        }
    }

    /**
     * Minimizes the number of payments required to settle all debts.
     */
    public void optimizeTransactions() {
        System.out.println("\n--- Optimized Settlements ---");

        // Separate creditors and debtors
        List<UserCopy> creditors = new ArrayList<>();
        List<UserCopy> debtors = new ArrayList<>();

        for (User user : users) {
            if (user.getBalance() > 0.01) {
                creditors.add(new UserCopy(user.getName(), user.getBalance()));
            } else if (user.getBalance() < -0.01) {
                debtors.add(new UserCopy(user.getName(), user.getBalance()));
            }
        }

        if (creditors.isEmpty() && debtors.isEmpty()) {
            System.out.println("All debts settled!");
            return;
        }

        int i = 0, j = 0;
        while (i < debtors.size() && j < creditors.size()) {
            UserCopy debtor = debtors.get(i);
            UserCopy creditor = creditors.get(j);

            double amountToPay = Math.min(-debtor.balance, creditor.balance);

            System.out.format("%s pays %s \u20B9%.2f\n", debtor.name, creditor.name, amountToPay);

            debtor.balance += amountToPay;
            creditor.balance -= amountToPay;

            if (Math.abs(debtor.balance) < 0.01)
                i++;
            if (Math.abs(creditor.balance) < 0.01)
                j++;
        }
    }

    // Helper class to avoid modifying original balances during optimization display
    private static class UserCopy {
        String name;
        double balance;

        UserCopy(String name, double balance) {
            this.name = name;
            this.balance = balance;
        }
    }

    public void saveData(String fileName) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this);
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public static ExpenseManager loadData(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            return (ExpenseManager) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ExpenseManager();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
            return new ExpenseManager();
        }
    }
}
