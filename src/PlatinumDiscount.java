class PlatinumDiscount implements ICustomerPlan {

    private String name = "Platinum Discount";
    protected double discount = 0.7;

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