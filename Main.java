import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ATM atm = new ATM(1000, 1234);
        ATM receiver = new ATM(0, 5678);

        Transaction transaction = new Transaction();

        // ===== ATM LOGIN =====
        System.out.println("===== ATM LOGIN =====");

        int attempts = 3;

        while (attempts > 0) {

            System.out.print("Enter ATM PIN: ");
            int enteredPin = sc.nextInt();

            if (enteredPin == atm.getPin()) {
                System.out.println("\nLogin Successful!");
                break;
            }

            attempts--;

            if (attempts == 0) {
                System.out.println("Too many wrong attempts!");
                System.out.println("ATM Locked.");
                System.exit(0);
            }

            System.out.println("Wrong PIN!");
            System.out.println("Attempts Left: " + attempts);
        }

        // ===== MAIN MENU =====
        while (true) {

            System.out.println("\n==============================");
            System.out.println("      ATM MANAGEMENT SYSTEM");
            System.out.println("==============================");
            System.out.println("1. View Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nCurrent Balance: ₹" + atm.getBalance());

                    break;

                case 2:

                    System.out.print("Enter Deposit Amount: ₹");
                    int deposit = sc.nextInt();

                    if (deposit > 0) {

                        atm.deposit(deposit);

                        transaction.addTransaction("Deposited ₹" + deposit);

                        System.out.println("Deposit Successful!");

                    } else {

                        System.out.println("Invalid Amount!");

                    }

                    break;

                case 3:

                    System.out.print("Enter Withdraw Amount: ₹");
                    int withdraw = sc.nextInt();

                    if (withdraw <= 0) {

                        System.out.println("Invalid Amount!");

                    } else if (atm.withdraw(withdraw, atm.getPin())) {

                        transaction.addTransaction("Withdrawn ₹" + withdraw);

                        System.out.println("Withdrawal Successful!");

                    } else {

                        System.out.println("Insufficient Balance!");

                    }

                    break;

                case 4:

                    System.out.print("Enter Transfer Amount: ₹");
                    int transfer = sc.nextInt();

                    if (transfer <= 0) {

                        System.out.println("Invalid Amount!");

                    } else if (atm.transfer(transfer, receiver, atm.getPin())) {

                        transaction.addTransaction("Transferred ₹" + transfer);

                        System.out.println("Transfer Successful!");

                    } else {

                        System.out.println("Insufficient Balance!");

                    }

                    break;

                case 5:

                    transaction.showHistory();

                    break;

                case 6:

                    System.out.println("\nThank You For Using Our ATM!");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");

            }

        }

    }

}