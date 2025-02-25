import java.util.ArrayList;

// Supermarket class
<<<<<<< HEAD
public class Supermarket {
=======
public class SupermarketController {
>>>>>>> dev_ilias
    private static final String ID_PREFIX = "MERCH";
    private String name;
    private String merchantId;
    private double xCoordinate;
    private double yCoordinate;

<<<<<<< HEAD
    public Supermarket(String name, double xCoordinate, double yCoordinate) {
=======
    public SupermarketController(String name, double xCoordinate, double yCoordinate) {
>>>>>>> dev_ilias
        this.merchantId = ID_PREFIX + IdGenerator.getNextId(ID_PREFIX);
        this.name = name;
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
    }

    // Getters
    public double getXCoordinate() { return xCoordinate; }
    public double getYCoordinate() { return yCoordinate; }

    public String getMerchantId() {
        return merchantId;
    }

    public double processOrder(ArrayList<Item> items, Customer customer, BankCard card, Bank bank) {
        double subtotal = calculateSubtotal(items);
        double totalWeight = calculateTotalWeight(items);
        double distance = customer.calculateDistanceToSupermarket(this);
        double deliveryFee = DeliveryCalculator.calculateDeliveryFee(totalWeight, distance, customer);
<<<<<<< HEAD
        
        double total = subtotal + deliveryFee;
        
=======

        double total = subtotal + deliveryFee;

>>>>>>> dev_ilias
        // Process payment through the provided bank
        if (bank.processTransaction(card.getCardNumber(), total)) {
            scheduleDelivery(items, customer, distance);
            return total;
        }
<<<<<<< HEAD
        
=======

>>>>>>> dev_ilias
        throw new RuntimeException("Payment failed");
    }

    private double calculateSubtotal(ArrayList<Item> items) {
        return items.stream().mapToDouble(Item::getTotalPrice).sum();
    }

    private double calculateTotalWeight(ArrayList<Item> items) {
        return items.stream().mapToDouble(item -> item.getWeight() * item.getQuantity()).sum();
    }

    private void scheduleDelivery(ArrayList<Item> items, Customer customer, double distance) {
        System.out.println("Scheduling delivery for customer " + customer.getId());
        System.out.println("Delivery distance: " + distance + " km");
        System.out.println("Estimated delivery time: " + calculateEstimatedDeliveryTime(distance) + " minutes");
    }

    private int calculateEstimatedDeliveryTime(double distance) {
        return (int) (distance * 2 + 30); // Base 30 minutes + 2 minutes per km
    }
}
