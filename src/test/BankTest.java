import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class BankTest {
    private Bank bank;
    private Customer customer;
    private CustomerBankAccount account;
    private CreditCardPayment creditCard;
    private DebitCardPayment debitCard;

    @Before
    public void setUp() {
        bank = new Bank();
        customer = new Customer("John", "Doe", new PlatinumDiscount(), 10.0, 20.0);
        account = new CustomerBankAccount(1000.0);
        creditCard = new CreditCardPayment("1234567890123456", "1234", "12/25", "123", customer);
        debitCard = new DebitCardPayment("9876543210987654", "5678", "11/24", "456", customer);
        
        account.addCard(creditCard);
        account.addCard(debitCard);
        bank.addCustomerAccount(customer, account);
    }

    @Test
    public void testValidTransaction() {
        assertTrue(bank.processTransaction(creditCard.getCardNumber(), 500.0));
        assertEquals(500.0, account.getBalance(), 0.01);
    }

    @Test
    public void testInsufficientFunds() {
        assertFalse(bank.processTransaction(creditCard.getCardNumber(), 1500.0));
        assertEquals(1000.0, account.getBalance(), 0.01);
    }

    @Test
    public void testInvalidCard() {
        assertFalse(bank.processTransaction("invalid_card", 100.0));
    }

    @Test
    public void testMultipleTransactions() {
        assertTrue(bank.processTransaction(creditCard.getCardNumber(), 300.0));
        assertTrue(bank.processTransaction(debitCard.getCardNumber(), 400.0));
        assertEquals(300.0, account.getBalance(), 0.01);
    }

    @Test(expected = IllegalStateException.class)
    public void testOverdraft() {
        account.deductAmount(1500.0);
    }

    @Test
    public void testCardVerification() {
        assertTrue(account.hasCard(creditCard.getCardNumber()));
        assertTrue(account.hasCard(debitCard.getCardNumber()));
        assertFalse(account.hasCard("invalid_card"));
    }
} 