import java.util.ArrayList;

// Customer class
public class Customer {
    private static final String ID_PREFIX = "CUST";
    private String firstName;
    private String surname;
    private String id;
    private ICustomerPlan customerPlan;
    private double xCoordinate;
    private double yCoordinate;
    private ArrayList<BankCard> cards;

    public Customer(String firstName, String surname, ICustomerPlan customerPlan, 
                   double xCoordinate, double yCoordinate) {
        this.id = ID_PREFIX + IdGenerator.getNextId(ID_PREFIX);
        this.firstName = firstName;
        this.surname = surname;
        this.customerPlan = customerPlan;
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
        this.cards = new ArrayList<>();
    }

    public void addCard(BankCard card) {
        cards.add(card);
    }

    public String getId() {
        return id;
    }

    public double getDeliveryDiscount() {
        return customerPlan.getDeliveryDiscount();
    }

    public double applyDiscount(double price) {
        return price * (1 - customerPlan.getDiscount());
    }

    // Méthode pour calculer la distance entre le client et le supermarché
    public double calculateDistanceToSupermarket(SupermarketController supermarketController) {
        double dx = supermarketController.getXCoordinate() - this.xCoordinate;
        double dy = supermarketController.getYCoordinate() - this.yCoordinate;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // Getters et setters
    public double getXCoordinate() { return xCoordinate; }
    public double getYCoordinate() { return yCoordinate; }
}
