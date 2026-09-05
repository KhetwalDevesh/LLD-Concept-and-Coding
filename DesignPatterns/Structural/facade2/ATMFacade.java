package DesignPatterns.Structural.facade2;

class AccountService {
    boolean hasBalance(String acc, double amount) {
        return true;
    }
}

class SecurityService {
    boolean verifyPin(String acc, String pin) {
        return true;
    }
}

class LedgerService {
    void debit(String acc, double amount) {
        System.out.println("Amount : " + amount + " debited from account" + acc);
    }
}

class BankFacade {
    private final AccountService account = new AccountService();
    private final SecurityService security = new SecurityService();
    private final LedgerService ledger = new LedgerService();

    void withdraw(String acc, String pin, double amount) {
        if (!security.verifyPin(acc, pin)) {
            System.out.println("Wrong pin!");
            return;
        }
        if (!account.hasBalance(acc, amount)) {
            System.out.println("Not enough balance int the account");
            return;
        }
        ledger.debit(acc, amount);
    }
}

public class ATMFacade {
    public static void main(String[] args) {
        BankFacade atm = new BankFacade();
        atm.withdraw("123", "1234", 500);
    }
}
