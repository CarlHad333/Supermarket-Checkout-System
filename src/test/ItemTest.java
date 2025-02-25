import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ItemTest {
    private Item milkItem;
    private Item vegetableItem;
    private Item noDiscountItem;

    @Before
    public void setUp() {
        milkItem = new Item("Milk", 2.50, 2, new DairyProductsCategoryDiscount(), 1.0);
        vegetableItem = new Item("Carrots", 1.50, 3, new FreshVegetablesCategoryDiscount(), 0.5);
        noDiscountItem = new Item("Book", 10.0, 1, new NoItemDiscount(), 0.3);
    }

    @Test
    public void testTotalPriceCalculation() {
        assertEquals(4.75, milkItem.getTotalPrice(), 0.01);
        assertEquals(4.05, vegetableItem.getTotalPrice(), 0.01);
        assertEquals(10.0, noDiscountItem.getTotalPrice(), 0.01);
    }

    @Test
    public void testDairyDiscount() {
        DairyProductsCategoryDiscount discount = new DairyProductsCategoryDiscount();
        assertEquals(9.5, discount.applyCategoryDiscount(10.0), 0.01); // 5% off
    }

    @Test
    public void testVegetableDiscount() {
        FreshVegetablesCategoryDiscount discount = new FreshVegetablesCategoryDiscount();
        assertEquals(9.0, discount.applyCategoryDiscount(10.0), 0.01); // 10% off
    }

    @Test
    public void testNoDiscount() {
        NoItemDiscount discount = new NoItemDiscount();
        assertEquals(10.0, discount.applyCategoryDiscount(10.0), 0.01);
    }

    @Test
    public void testItemWeight() {
        assertEquals(1.0, milkItem.getWeight(), 0.01);
        assertEquals(0.5, vegetableItem.getWeight(), 0.01);
    }

    @Test
    public void testItemQuantity() {
        assertEquals(2, milkItem.getQuantity());
        assertEquals(3, vegetableItem.getQuantity());
    }

    @Test
    public void testItemCreation() {
        Item item = new Item("Test Item", 10.0, 1, new NoItemDiscount(), 1.0);
        assertNotNull(item);
    }

    @Test
    public void testTotalPriceWithQuantity() {
        Item item = new Item("Test Item", 10.0, 3, new NoItemDiscount(), 1.0);
        assertEquals(30.0, item.getTotalPrice(), 0.01);
    }

    @Test
    public void testTotalPriceWithDiscounts() {
        // Test with dairy discount (5% off)
        Item dairyItem = new Item("Milk", 100.0, 1, new DairyProductsCategoryDiscount(), 1.0);
        assertEquals(95.0, dairyItem.getTotalPrice(), 0.01);

        // Test with vegetables discount (10% off)
        Item vegItem = new Item("Carrot", 100.0, 1, new FreshVegetablesCategoryDiscount(), 1.0);
        assertEquals(90.0, vegItem.getTotalPrice(), 0.01);
    }

    @Test
    public void testTotalWeightCalculation() {
        Item heavyItem = new Item("Heavy Item", 10.0, 5, new NoItemDiscount(), 2.0);
        assertEquals(2.0, heavyItem.getWeight(), 0.01);
    }

    @Test
    public void testDiscountCombinations() {
        // Test all discount types with different prices and quantities
        Item dairyBulk = new Item("Milk Bulk", 100.0, 3, new DairyProductsCategoryDiscount(), 1.0);
        Item vegBulk = new Item("Carrot Bulk", 100.0, 2, new FreshVegetablesCategoryDiscount(), 0.5);
        Item noDiscountBulk = new Item("Regular Item", 100.0, 4, new NoItemDiscount(), 1.0);

        assertEquals(285.0, dairyBulk.getTotalPrice(), 0.01); // (100 * 0.95) * 3
        assertEquals(180.0, vegBulk.getTotalPrice(), 0.01);   // (100 * 0.90) * 2
        assertEquals(400.0, noDiscountBulk.getTotalPrice(), 0.01); // 100 * 4
    }

    @Test
    public void testDiscountModification() {
        DairyProductsCategoryDiscount dairyDiscount = new DairyProductsCategoryDiscount();
        dairyDiscount.setDiscount(0.8); // 20% off instead of default 5%
        
        Item dairyItem = new Item("Special Milk", 100.0, 1, dairyDiscount, 1.0);
        assertEquals(80.0, dairyDiscount.applyCategoryDiscount(100.0), 0.01);
    }

    @Test
    public void testZeroPriceAndQuantity() {
        Item freeItem = new Item("Free Item", 0.0, 1, new NoItemDiscount(), 1.0);
        Item zeroQuantity = new Item("Zero Quantity", 10.0, 0, new NoItemDiscount(), 1.0);
        
        assertEquals(0.0, freeItem.getTotalPrice(), 0.01);
        assertEquals(0.0, zeroQuantity.getTotalPrice(), 0.01);
    }
} 