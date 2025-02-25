import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, CustomerBankAccount> accounts;

    public Bank() {
        this.accounts = new HashMap<>();
    }

    public void addCustomerAccount(Customer customer, CustomerBankAccount account) {
        accounts.put(String.valueOf(customer.getId()), account);
    }

    public boolean validateTransaction(String cardNumber, double amount) {
        CustomerBankAccount account = findAccountByCardNumber(cardNumber);
        if (account == null) return false;
        return account.getBalance() >= amount;
    }

    public boolean processTransaction(String cardNumber, double amount) {
        CustomerBankAccount account = findAccountByCardNumber(cardNumber);
        if (account == null || !validateTransaction(cardNumber, amount)) return false;
        
        account.deductAmount(amount);
        System.out.println("Transaction processed: " + amount + "€ from card " + cardNumber);
        return true;
    }

    private CustomerBankAccount findAccountByCardNumber(String cardNumber) {
        return accounts.values().stream()
            .filter(acc -> acc.hasCard(cardNumber))
            .findFirst()
            .orElse(null);
    }
} 