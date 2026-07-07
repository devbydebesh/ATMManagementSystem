public class ATM {

    private int balance;
    private int pin;

    public ATM(int balance, int pin) {
        this.balance = balance;
        this.pin = pin;
    }

    public int getBalance() {
        return balance;
    }

    public int getPin() {
        return pin;
    }

    public void deposit(int amount) {
        balance += amount;
    }

    public boolean withdraw(int amount, int enteredPin) {

        if (enteredPin != pin) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }

    public boolean transfer(int amount, ATM receiver, int enteredPin) {

        if (enteredPin != pin) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        balance -= amount;
        receiver.deposit(amount);

        return true;
    }
}