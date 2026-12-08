import java.util.ArrayList;
import java.util.Scanner;

public class ATM {
    private Account account;
    private Bank bank;
    private ArrayList<Transaction> transactions = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public ATM(Account account, Bank bank) {
        this.account = account;
        this.bank = bank;
    }

    public void start() {
        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;

                case 2:
                    withdraw();
                    break;

                case 3:
                    deposit();
                    break;

                case 4:
                    transfer();
                    break;

                case 5:
                    showHistory();
                    break;

                case 6:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    private void checkBalance() {
        System.out.println("Available Balance: Rs. " + account.getBalance());
    }

    private void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if (account.withdraw(amount)) {
            transactions.add(new Transaction("Withdrawal", amount));
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    private void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();

        if (amount > 0) {
            account.deposit(amount);
            transactions.add(new Transaction("Deposit", amount));
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    private void transfer() {
        System.out.print("Enter recipient User ID: ");
        String recipientId = sc.next();

        Account recipient = bank.findAccount(recipientId);

        if (recipient == null) {
            System.out.println("Recipient account not found!");
            return;
        }

        if (recipient.getUserId().equals(account.getUserId())) {
            System.out.println("You cannot transfer money to your own account!");
            return;
        }

        System.out.print("Enter amount to transfer: ");
        double amount = sc.nextDouble();

        if (account.withdraw(amount)) {
            recipient.deposit(amount);
            transactions.add(new Transaction("Transfer to " + recipientId, amount));
            System.out.println("Transfer successful!");
        } else {
            System.out.println("Transfer failed! Check amount or balance.");
        }
    }

    private void showHistory() {
        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
        } else {
            for (Transaction transaction : transactions) {
                System.out.println(transaction);
            }
        }
    }
}