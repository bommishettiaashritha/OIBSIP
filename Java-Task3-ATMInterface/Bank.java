import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    public Bank() {
        accounts.add(new Account("user123", 1234, 10000));
        accounts.add(new Account("user456", 5678, 15000));
    }

    public Account authenticate(String userId, int pin) {
        for (Account account : accounts) {
            if (account.getUserId().equals(userId)
                    && account.validatePin(pin)) {
                return account;
            }
        }
        return null;
    }

    public Account findAccount(String userId) {
        for (Account account : accounts) {
            if (account.getUserId().equals(userId)) {
                return account;
            }
        }
        return null;
    }
}