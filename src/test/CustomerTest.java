import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CustomerTest {
    private Customer customer;
    private SupermarketController supermarket;
    private CustomerBankAccount account;
    private CreditCardPayment creditCard;
    private DebitCardPayment debitCard;

    @Before
    public void setUp() {
        customer = new Customer("John", "Doe", new PlatinumDiscount(), 10.0, 20.0);
        supermarket = new SupermarketController("SuperStore", 0.0, 0.0);
        account = new CustomerBankAccount(1000.0);
        creditCard = new CreditCardPayment("1234567890123456", "1234", "12/25", "123", customer);
        debitCard = new DebitCardPayment("9876543210987654", "5678", "11/24", "456", customer);
    }

    @Test
    public void testCustomerCreation() {
        assertNotNull(customer);
        assertTrue(customer.getId().startsWith("CUST"));
        assertTrue(customer.getId().length() > 4); // CUST + at least one digit
    }

    @Test
    public void testCustomerLocation() {
        assertEquals(10.0, customer.getXCoordinate(), 0.01);
        assertEquals(20.0, customer.getYCoordinate(), 0.01);
    }

    @Test
    public void testDistanceCalculationZero() {
        SupermarketController localMarket = new SupermarketController("Local", 10.0, 20.0);
        assertEquals(0.0, customer.calculateDistanceToSupermarket(localMarket), 0.01);
    }

    @Test
    public void testDistanceCalculationNegativeCoordinates() {
        SupermarketController negativeMarket = new SupermarketController("Negative", -10.0, -20.0);
        double expectedDistance = Math.sqrt(Math.pow(-10.0 - 10.0, 2) + Math.pow(-20.0 - 20.0, 2));
        assertEquals(expectedDistance, customer.calculateDistanceToSupermarket(negativeMarket), 0.01);
    }

    @Test
    public void testPlatinumDiscountCalculation() {
        double originalPrice = 100.0;
        assertEquals(70.0, customer.applyDiscount(originalPrice), 0.01);
    }

    @Test
    public void testMultipleCardsManagement() {
        customer.addCard(creditCard);
        customer.addCard(debitCard);
        CreditCardPayment secondCreditCard = new CreditCardPayment(
            "1111222233334444", "9999", "12/26", "789", customer);
        customer.addCard(secondCreditCard);
        
        account.addCard(creditCard);
        account.addCard(debitCard);
        account.addCard(secondCreditCard);
        
        assertTrue(account.hasCard(creditCard.getCardNumber()));
        assertTrue(account.hasCard(debitCard.getCardNumber()));
        assertTrue(account.hasCard(secondCreditCard.getCardNumber()));
    }

    @Test
    public void testCustomerPlanChanges() {
        Customer customer = new Customer("John", "Doe", new PlatinumDiscount(), 10.0, 20.0);
        assertEquals(1.0, customer.getDeliveryDiscount(), 0.01);
        
        customer = new Customer("John", "Doe", new PrimeDiscount(), 10.0, 20.0);
        assertEquals(0.5, customer.getDeliveryDiscount(), 0.01);
        
        customer = new Customer("John", "Doe", new NoDiscount(), 10.0, 20.0);
        assertEquals(0.0, customer.getDeliveryDiscount(), 0.01);
    }
} 