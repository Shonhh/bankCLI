import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private String type;
    private double amount;
    private String date;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
    }

    @Override
    public String toString() {
        return String.format("%s: $%.2f [%s]", type, amount, date);
    }
}
