import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class POSTest {
    private POS pos;
    private Customer customer;
    private CreditCardPayment creditCard;
    private DebitCardPayment debitCard;
    private BankAuthorizationSystem bankAuthSystem;

    @Before
    public void setUp() {
        pos = new POS();
        customer = new Customer("John", "Doe", new PlatinumDiscount(), 10.0, 20.0);
        creditCard = new CreditCardPayment("1234567890123456", "1234", "12/25", "123", customer);
        debitCard = new DebitCardPayment("9876543210987654", "5678", "11/24", "456", customer);
        bankAuthSystem = new BankAuthorizationSystem();
    }

    @Test
    public void testPaymentWithoutStrategy() {
        assertFalse(pos.processPayment(100.0));
    }

    @Test
    public void testValidCreditCardPayment() {
        pos.setPaymentStrategy(creditCard);
        assertTrue(pos.processPayment(100.0));
    }

    @Test
    public void testValidDebitCardPayment() {
        pos.setPaymentStrategy(debitCard);
        assertTrue(pos.processPayment(100.0));
    }

    @Test
    public void testPaymentAboveLimit() {
        pos.setPaymentStrategy(creditCard);
        assertFalse(pos.processPayment(15000.0));
    }

    @Test
    public void testReceiptPrinting() {
        pos.setPaymentStrategy(creditCard);
        pos.processPayment(100.0);
        pos.printReceipt(); // Should print receipt

        pos = new POS();
        pos.printReceipt(); // Should show no transaction message
    }

    @Test
    public void testCardVerificationFailure() {
        CreditCardPayment invalidCard = new CreditCardPayment(null, "1234", "12/25", "123", customer);
        pos.setPaymentStrategy(invalidCard);
        assertFalse(pos.processPayment(100.0));
    }

    @Test
    public void testMultipleTransactions() {
        pos.setPaymentStrategy(creditCard);
        assertTrue(pos.processPayment(100.0));
        assertTrue(pos.processPayment(200.0));
        
        pos.setPaymentStrategy(debitCard);
        assertTrue(pos.processPayment(300.0));
    }
} 