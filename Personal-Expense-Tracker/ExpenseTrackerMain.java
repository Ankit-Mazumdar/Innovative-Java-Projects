import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ExpenseTrackerMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        while (true) {
            System.out.println("\n===== PERSONAL EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. Display Expenses");
            System.out.println("3. Monthly Report");
            System.out.println("4. Highest Expense Category");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            String choiceInput = sc.nextLine().trim();

            switch (choiceInput) {

                // =========================
                // 1. ADD EXPENSE
                // =========================
                case "1":
                    System.out.print("Enter Amount: ");
                    String amountInput = sc.nextLine().trim();
                    double amount;
                    try {
                        amount = Double.parseDouble(amountInput);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount! Returning to main menu.");
                        break;
                    }

                    System.out.println("\nSelect Category:");
                    System.out.println("1. Food");
                    System.out.println("2. Travel");
                    System.out.println("3. Shopping");
                    System.out.println("4. Bills");
                    System.out.println("5. Entertainment");

                    System.out.print("Enter Category Choice: ");
                    String categoryInput = sc.nextLine().trim();

                    String category;
                    switch (categoryInput) {
                        case "1": category = "Food"; break;
                        case "2": category = "Travel"; break;
                        case "3": category = "Shopping"; break;
                        case "4": category = "Bills"; break;
                        case "5": category = "Entertainment"; break;
                        default:  category = null; break;
                    }

                    if (category == null) {
                        System.out.println("Invalid Category Choice!");
                        break;
                    }

                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String inputDate = sc.nextLine().trim();

                    LocalDate date;
                    try {
                        date = LocalDate.parse(inputDate);
                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date format!");
                        break;
                    }

                    Expense expense = new Expense(amount, category, date);
                    manager.addExpense(expense);
                    break;

                // =========================
                // 2. DISPLAY EXPENSES
                // =========================
                case "2":
                    manager.displayExpenses();
                    break;

                // =========================
                // 3. MONTHLY REPORT
                // =========================
                case "3":
                    System.out.print("Enter Month (1-12): ");
                    String monthInput = sc.nextLine().trim();
                    System.out.print("Enter Year: ");
                    String yearInput = sc.nextLine().trim();

                    try {
                        int month = Integer.parseInt(monthInput);
                        int year = Integer.parseInt(yearInput);
                        manager.generateMonthlyReport(month, year);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid month or year integers!");
                    }
                    break;

                // =========================
                // 4. HIGHEST CATEGORY
                // =========================
                case "4":
                    manager.highestExpenseCategory();
                    break;

                // =========================
                // 5. EXIT
                // =========================
                case "5":
                    System.out.println("Exiting Program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
                    break;
            }
        }
    }
}