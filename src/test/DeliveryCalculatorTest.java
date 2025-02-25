import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class DeliveryCalculatorTest {
    private Customer platinumCustomer;
    private Customer primeCustomer;
    private Customer regularCustomer;

    @Before
    public void setUp() {
        platinumCustomer = new Customer("John", "Doe", new PlatinumDiscount(), 10.0, 20.0);
        primeCustomer = new Customer("Jane", "Doe", new PrimeDiscount(), 15.0, 25.0);
        regularCustomer = new Customer("Jim", "Doe", new NoDiscount(), 5.0, 10.0);
    }

    @Test
    public void testBasicDeliveryFee() {
        double fee = DeliveryCalculator.calculateDeliveryFee(5.0, 20.0, regularCustomer);
        assertEquals(15.0, fee, 0.01); // Base fee for under threshold
    }

    @Test
    public void testDeliveryFeeOverWeightThreshold() {
        double fee = DeliveryCalculator.calculateDeliveryFee(15.0, 20.0, regularCustomer);
        assertTrue(fee > 15.0); // Should be more than base fee
    }

    @Test
    public void testDeliveryFeeOverDistanceThreshold() {
        double fee = DeliveryCalculator.calculateDeliveryFee(5.0, 35.0, regularCustomer);
        assertTrue(fee > 15.0); // Should be more than base fee
    }

    @Test
    public void testPlatinumCustomerDeliveryFee() {
        double fee = DeliveryCalculator.calculateDeliveryFee(15.0, 35.0, platinumCustomer);
        assertEquals(0.0, fee, 0.01); // Should be free
    }

    @Test
    public void testPrimeCustomerDeliveryFee() {
        double fee = DeliveryCalculator.calculateDeliveryFee(15.0, 35.0, primeCustomer);
        double regularFee = DeliveryCalculator.calculateDeliveryFee(15.0, 35.0, regularCustomer);
        assertEquals(regularFee * 0.5, fee, 0.01); // Should be half price
    }
} 