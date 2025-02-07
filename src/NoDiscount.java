public class NoDiscount implements ICustomerPlan {
    public double applyDiscount(double price) {
        return price;
    }
}