public class NoDiscount implements ICustomerPlan {

    private String name = "No Discount";
    protected double discount = 0;
    protected double deliverydiscount = 0;

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getDeliveryDiscount() {
        return deliverydiscount;
    }

    public String getName() {
        return name;
    }

    @Override
    public double getDiscount() {
        return discount;
    }
}