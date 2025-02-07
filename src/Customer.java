// Customer class
public class Customer {
    private String firstName;
    private String surname;
    private int id;
    private ICustomerPlan ICustomerPlan;

    public Customer(String firstName, String surname, int id, ICustomerPlan customerPlan) {
        this.firstName = firstName;
        this.surname = surname;
        this.id = id;
        this.ICustomerPlan = customerPlan;
    }

    public double applyDiscount(double price) {
        return ICustomerPlan.applyDiscount(price);
    }
}