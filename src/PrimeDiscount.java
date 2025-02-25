public class PrimeDiscount implements ICustomerPlan {

    private String name = "Prime Discount";
    protected double discount = 0.2;
    protected double deliverydiscount = 0.5;

    public double getDiscount() {
        return discount;
    }

    @Override
    public double getDeliveryDiscount() {
        return deliverydiscount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getName() {
        return name;
    }
}