import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class PaymentSystemTest {
    private Customer customer;
    private CreditCardPayment creditCard;
    private DebitCardPayment debitCard;
    private Bank bank;
    private CustomerBankAccount account;

    @Before
    public void setUp() {
        customer = new Customer("John", "Doe", new PlatinumDiscount(), 10.0, 20.0);
        creditCard = new CreditCardPayment("1234567812345678" ,"1234", "12/25", "123", customer);
        debitCard = new DebitCardPayment("8765432187654321" ,"5678", "11/24", "456", customer);
        
        bank = new Bank();
        account = new CustomerBankAccount(1000.0);
        account.addCard(creditCard);
        account.addCard(debitCard);
        bank.addCustomerAccount(customer, account);
    }

    @Test
    public void testCreditCardVerification() {
        assertTrue(creditCard.verifyPayment());
    }

    @Test
    public void testDebitCardVerification() {
        assertTrue(debitCard.verifyPayment());
    }

    @Test
    public void testSuccessfulTransaction() {
        assertTrue(bank.processTransaction(creditCard.getCardNumber(), 500.0));
        assertEquals(500.0, account.getBalance(), 0.01);
    }

    @Test
    public void testTransactionWithInsufficientFunds() {
        assertFalse(bank.processTransaction(creditCard.getCardNumber(), 1500.0));
        assertEquals(1000.0, account.getBalance(), 0.01);
    }

    @Test
    public void testInvalidCardTransaction() {
        assertFalse(bank.processTransaction("invalid_card", 100.0));
    }
} 