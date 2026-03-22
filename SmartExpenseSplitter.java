import java.util.*;

/**
 * Main application class for Smart Expense Splitter.
 */
public class SmartExpenseSplitter {
    private static final String DATA_FILE = "expense_data.ser";
    private static Scanner scanner = new Scanner(System.in);
    private static ExpenseManager manager;

    public static void main(String[] args) {
        manager = ExpenseManager.loadData(DATA_FILE);
        
        System.out.println("Welcome to Smart Expense Splitter!");
        
        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Add User");
            System.out.println("2. Add Expense");
            System.out.println("3. Show Balances");
            System.out.println("4. Optimize Transactions");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addUser();
                    break;
                case 2:
                    addExpense();
                    break;
                case 3:
                    manager.showBalances();
                    break;
                case 4:
                    manager.optimizeTransactions();
                    break;
                case 5:
                    manager.saveData(DATA_FILE);
                    System.out.println("Exiting. Data saved. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addUser() {
        System.out.print("Enter user name: ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) {
            manager.addUser(name);
            System.out.println("User added successfully.");
        } else {
            System.out.println("Name cannot be empty.");
        }
    }

    private static void addExpense() {
        if (manager.getUsers().isEmpty()) {
            System.out.println("No users available. Add users first.");
            return;
        }

        System.out.print("Enter expense description: ");
        String description = scanner.nextLine();

        System.out.print("Enter amount: ");
        double amount;
        try {
            amount = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
            return;
        }

        System.out.print("Enter name of user who paid: ");
        String payerName = scanner.nextLine();
        if (manager.getUser(payerName) == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("Enter names of participants involved (separated by commas): ");
        String participantsStr = scanner.nextLine();
        String[] participantNamesArr = participantsStr.split(",");
        List<String> involvedUserNames = new ArrayList<>();
        for (String name : participantNamesArr) {
            involvedUserNames.add(name.trim());
        }

        manager.addExpense(description, amount, payerName, involvedUserNames);
        System.out.println("Expense added and balances updated.");
    }
}
