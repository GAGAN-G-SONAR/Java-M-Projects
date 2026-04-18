import java.util.*;

class Expense {
    String category;
    double amount;

    Expense(String category, double amount) {
        this.category = category;
        this.amount = amount;
    }
}

public class ExpenseTracker {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Expense> expenses = new ArrayList<>();

    // ADD EXPENSE
    public static void addExpense() {
        System.out.print("Enter category (Food/Travel/Bills/etc): ");
        String category = sc.next();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        expenses.add(new Expense(category, amount));
        System.out.println("Expense added!");
    }

    // VIEW ALL EXPENSES
    public static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }

        System.out.println("\n--- All Expenses ---");
        for (int i = 0; i < expenses.size(); i++) {
            Expense e = expenses.get(i);
            System.out.println((i + 1) + ". " + e.category + " - " + e.amount);
        }
    }

    // TOTAL EXPENSE
    public static void viewTotal() {
        double sum = 0;

        for (Expense e : expenses) {
            sum += e.amount;
        }

        System.out.println("Total Expense: " + sum);
    }

    // DELETE EXPENSE
    public static void deleteExpense() {
        viewExpenses();

        if (expenses.isEmpty()) return;

        System.out.print("Enter expense number to delete: ");
        int index = sc.nextInt();

        if (index > 0 && index <= expenses.size()) {
            expenses.remove(index - 1);
            System.out.println("Expense deleted!");
        } else {
            System.out.println("Invalid index!");
        }
    }

    // CATEGORY WISE TOTAL
    public static void categorySummary() {
        HashMap<String, Double> map = new HashMap<>();

        for (Expense e : expenses) {
            map.put(e.category,
                    map.getOrDefault(e.category, 0.0) + e.amount);
        }

        System.out.println("\n--- Category Summary ---");
        for (String key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }
    }

    // MAIN MENU
    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. View Total");
            System.out.println("4. Delete Expense");
            System.out.println("5. Category Summary");
            System.out.println("6. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addExpense(); break;
                case 2: viewExpenses(); break;
                case 3: viewTotal(); break;
                case 4: deleteExpense(); break;
                case 5: categorySummary(); break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}