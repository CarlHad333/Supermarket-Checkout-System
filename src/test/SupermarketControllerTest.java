import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;

public class SupermarketControllerTest {
    private Customer customer;
    private SupermarketController supermarketController;
    private Item milk;
    private Item carrots;
    private Bank bank;
    private CustomerBankAccount account;
    private CreditCardPayment creditCard;

    @Before
    public void setUp() {
        // Setup customer
        customer = new Customer("John", "Doe", new PlatinumDiscount(), 10.0, 20.0);
        
        // Setup bank and account
        bank = new Bank();
        account = new CustomerBankAccount(1000.0);
        creditCard = new CreditCardPayment("1234567812345678","1234", "12/25", "123", customer);
        account.addCard(creditCard);
        customer.addCard(creditCard);
        bank.addCustomerAccount(customer, account);
        
        // Setup supermarket
        supermarketController = new SupermarketController("SuperStore", 0.0, 0.0);
        
        // Setup items
        milk = new Item("Milk", 2.50, 2, new DairyProductsCategoryDiscount(), 1.0);
        carrots = new Item("Carrots", 1.50, 3, new FreshVegetablesCategoryDiscount(), 0.5);
    }

    @Test
    public void testCustomerDistance() {
        double distance = customer.calculateDistanceToSupermarket(supermarketController);
        assertEquals(22.36, distance, 0.01);
    }

    @Test
    public void testItemTotalPrice() {
        assertEquals(4.75, milk.getTotalPrice(), 0.01);
        assertEquals(4.05, carrots.getTotalPrice(), 0.01);
    }

    @Test
    public void testPlatinumDiscount() {
        double price = 100.0;
        double discountedPrice = customer.applyDiscount(price);
        assertEquals(70.0, discountedPrice, 0.01);
    }

    @Test
    public void testDairyDiscount() {
        DairyProductsCategoryDiscount discount = new DairyProductsCategoryDiscount();
        double price = 100.0;
        assertEquals(95.0, discount.applyCategoryDiscount(price), 0.01);
    }

    @Test
    public void testVegetablesDiscount() {
        FreshVegetablesCategoryDiscount discount = new FreshVegetablesCategoryDiscount();
        double price = 100.0;
        assertEquals(90.0, discount.applyCategoryDiscount(price), 0.01);
    }

    @Test
    public void testCompleteOrderWithDelivery() {
        ArrayList<Item> items = new ArrayList<>();
        items.add(milk);
        items.add(carrots);
        
        // Process order
        double total = supermarketController.processOrder(items, customer, creditCard, bank);
        
        // Verify
        assertTrue(total > 0);
        assertTrue(total >= milk.getTotalPrice() + carrots.getTotalPrice()); // Should include delivery fee
        assertTrue(account.getBalance() < 1000.0); // Balance should be reduced
    }

    @Test(expected = RuntimeException.class)
    public void testOrderWithInsufficientFunds() {
        ArrayList<Item> items = new ArrayList<>();
        items.add(new Item("Expensive Item", 2000.0, 1, new NoItemDiscount(), 1.0));
        
        supermarketController.processOrder(items, customer, creditCard, bank);
    }
} 