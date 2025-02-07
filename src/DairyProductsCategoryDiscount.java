class DairyProductsCategoryDiscount implements IItemCategoryDiscount {

    private String name = "Dairy Products";
    protected double discount = 0.95;

    public double applyCategoryDiscount(double price) {
        return price * discount; // 5% discount
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getName() {
        return name;
    }
}