import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        int attempts = 0;
        Account account = null;

        System.out.println("===== WELCOME TO ATM =====");

        while (attempts < 3) {
            System.out.print("Enter User ID: ");
            String userId = sc.next();

            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            account = bank.authenticate(userId, pin);

            if (account != null) {
                System.out.println("Login successful!");
                break;
            } else {
                attempts++;
                System.out.println("Invalid User ID or PIN!");
                System.out.println("Attempts remaining: " + (3 - attempts));
            }
        }

        if (account != null) {
            ATM atm = new ATM(account, bank);
            atm.start();
        } else {
            System.out.println("Maximum login attempts reached. Access denied.");
        }

        sc.close();
    }
}