public class NoItemDiscount implements IItemCategoryDiscount {

    private String name = "No Discount";
    protected double discount = 1;

    public double applyCategoryDiscount(double price) {
        return price * discount; // 10% discount
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getName() {
        return name;
    }
}