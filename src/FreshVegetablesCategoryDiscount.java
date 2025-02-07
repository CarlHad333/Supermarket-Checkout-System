// Concrete category pricing policies
class FreshVegetablesCategoryDiscount implements IItemCategoryDiscount {

    private String name = "Fresh Vegetables";
    protected double discount = 0.9;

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