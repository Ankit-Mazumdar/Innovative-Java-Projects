import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ExpenseManager {

    private ArrayList<Expense> expenses;

    // Constructor
    public ExpenseManager() {
        expenses = new ArrayList<>();

        // AUTO LOAD CURRENT MONTH DATA
        loadCurrentMonthData();
    }

    // =========================
    // ADD EXPENSE
    // =========================
    public void addExpense(Expense expense) {
        expenses.add(expense);
        saveExpenseToFile(expense);

        System.out.println("Expense Added Successfully!");
    }

    // =========================
    // DISPLAY EXPENSES
    // =========================
    public void displayExpenses() {

        if (expenses.isEmpty()) {
            System.out.println("No Expenses Found!");
            return;
        }

        System.out.println("\n===== ALL EXPENSES =====");

        for (Expense expense : expenses) {
            System.out.println(expense);
        }
    }

    // =========================
    // MONTHLY REPORT
    // =========================
    public void generateMonthlyReport(int month, int year) {

        double total = 0;
        boolean found = false;

        for (Expense expense : expenses) {

            if (expense.getDate().getMonthValue() == month &&
                    expense.getDate().getYear() == year) {

                total += expense.getAmount();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Expenses Found For Given Month!");
            return;
        }

        System.out.println("\n===== MONTHLY REPORT =====");
        System.out.println("Month: " + month);
        System.out.println("Year: " + year);
        System.out.printf("Total Expense: %.2f\n", total);
    }

    // =========================
    // HIGHEST CATEGORY (WITH TIE)
    // =========================
    public void highestExpenseCategory() {

        if (expenses.isEmpty()) {
            System.out.println("No Expenses Found!");
            return;
        }

        HashMap<String, Double> categoryTotals = new HashMap<>();

        for (Expense expense : expenses) {

            categoryTotals.put(
                    expense.getCategory(),
                    categoryTotals.getOrDefault(expense.getCategory(), 0.0)
                            + expense.getAmount()
            );
        }

        double max = Double.MIN_VALUE;

        for (double value : categoryTotals.values()) {
            if (value > max) {
                max = value;
            }
        }

        System.out.println("\n===== HIGHEST EXPENSE CATEGORY =====");

        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {

            if (Math.abs(entry.getValue() - max) < 0.0001) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
    }

    // =========================
    // FILE HANDLING
    // =========================
    private String getFileName(LocalDate date) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MMMM-yyyy");

        return date.format(formatter) + ".txt";
    }

    // Save single expense
    private void saveExpenseToFile(Expense expense) {

        String fileName = getFileName(expense.getDate());

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter(fileName, true))) {

            bw.write(expense.getAmount() + "," +
                    expense.getCategory() + "," +
                    expense.getDate());

            bw.newLine();

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Load from file
    public void loadFromFile(String fileName) {

        File file = new File(fileName);

        if (!file.exists()) return;

        try (BufferedReader br =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                double amount = Double.parseDouble(data[0]);
                String category = data[1];
                LocalDate date = LocalDate.parse(data[2]);

                expenses.add(new Expense(amount, category, date));
            }

        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    // Auto load current month
    private void loadCurrentMonthData() {

        LocalDate now = LocalDate.now();

        String fileName = getFileName(now);

        loadFromFile(fileName);
    }
}
