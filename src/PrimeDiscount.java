public class PrimeDiscount implements ICustomerPlan {

    private String name = "Prime";
    protected double discount = 0.8;

    public double applyDiscount(double price) {
        return price * discount; // 20% discount
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getName() {
        return name;
    }
}