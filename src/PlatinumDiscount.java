class PlatinumDiscount implements ICustomerPlan {

    private String name = "Platinum Discount";
    protected double discount = 0.3;
    protected double deliverydiscount = 1;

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