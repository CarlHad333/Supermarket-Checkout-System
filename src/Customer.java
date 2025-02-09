// Customer class
public class Customer {
    private String firstName;
    private String surname;
    private int id;
    private ICustomerPlan customerPlan;
    private double xCoordinate;
    private double yCoordinate;

    public Customer(String firstName, String surname, int id, ICustomerPlan customerPlan, double xCoordinate, double yCoordinate) {
        this.firstName = firstName;
        this.surname = surname;
        this.id = id;
        this.customerPlan = customerPlan;
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
    }

    public double applyDiscount(double price) {
        return customerPlan.applyDiscount(price);
    }

    // Méthode pour calculer la distance entre le client et le supermarché
    public double calculateDistanceToSupermarket(Supermarket supermarket) {
        double dx = supermarket.getXCoordinate() - this.xCoordinate;
        double dy = supermarket.getYCoordinate() - this.yCoordinate;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // Getters et setters
    public double getXCoordinate() { return xCoordinate; }
    public double getYCoordinate() { return yCoordinate; }
}
