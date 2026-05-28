import java.time.LocalDate;

public class Expense {

    private double amount;
    private String category;
    private LocalDate date;

    // Constructor with validation
    public Expense(double amount, String category, LocalDate date) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        if (category == null || category.isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty");
        }

        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }

        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // Getters
    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }

    // Clean display format
    @Override
    public String toString() {
        return String.format(
                "Amount = %.2f | Category = %s | Date = %s",
                amount, category, date
        );
    }
}
