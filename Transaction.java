import java.util.ArrayList;

public class Transaction {

    private ArrayList<String> history;

    public Transaction() {
        history = new ArrayList<>();
    }

    public void addTransaction(String message) {
        history.add(message);
    }

    public void showHistory() {

        if (history.isEmpty()) {
            System.out.println("\nNo transactions found.");
            return;
        }

        System.out.println("\n===== Transaction History =====");

        for (String transaction : history) {
            System.out.println(transaction);
        }
    }
}