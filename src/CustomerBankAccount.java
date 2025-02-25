import java.util.ArrayList;

public class CustomerBankAccount {
    private static final String ID_PREFIX = "ACC";
    private String accountNumber;
    private double balance;
    private ArrayList<BankCard> cards;

    public CustomerBankAccount(double initialBalance) {
        this.accountNumber = ID_PREFIX + IdGenerator.getNextId(ID_PREFIX);
        this.balance = initialBalance;
        this.cards = new ArrayList<BankCard>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void addCard(BankCard card) {
        cards.add(card);
    }

    public boolean hasCard(String cardNumber) {
        return cards.stream().anyMatch(card -> card.getCardNumber().equals(cardNumber));
    }

    public double getBalance() {
        return balance;
    }

    public void deductAmount(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            throw new IllegalStateException("Insufficient funds");
        }
    }

    public BankCard getCardByNumber(String cardNumber) {
        return cards.stream()
            .filter(card -> card.getCardNumber().equals(cardNumber))
            .findFirst()
            .orElse(null);
    }
} 